package com.example.candidateservice.cvanalysis;

import com.example.common.exception.BusinessException;
import com.example.candidateservice.candidate.CandidateErrorCodes;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.stereotype.Service;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import java.io.File;
import java.io.IOException;
import java.net.http.HttpClient;
import java.time.Duration;

import org.springframework.http.HttpStatus;

@Service
public class FileStorageService {

    private final RestClient tikaClient;

    public FileStorageService(
            RestClient.Builder restClientBuilder,
            @Value("${app.tika-server-url:http://localhost:9998}") String tikaServerUrl,
            @Value("${app.tika.connect-timeout:5s}") Duration connectTimeout,
            @Value("${app.tika.read-timeout:2m}") Duration readTimeout
    ) {
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(connectTimeout)
                .build();
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(readTimeout);
        this.tikaClient = restClientBuilder.clone()
                .baseUrl(tikaServerUrl)
                .requestFactory(requestFactory)
                .build();
    }

    public String extractText(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.isFile()) {
            throw BusinessException.notFound(CandidateErrorCodes.CV_NOT_FOUND,
                    "Le fichier CV associé au candidat est introuvable.");
        }

        try {
            MediaType contentType = MediaTypeFactory.getMediaType(file.getName())
                    .orElse(MediaType.APPLICATION_OCTET_STREAM);
            return tikaClient.put()
                    .uri("/tika")
                    .contentType(contentType)
                    .accept(MediaType.TEXT_PLAIN)
                    .body(new FileSystemResource(file))
                    .retrieve()
                    .body(String.class);
        } catch (ResourceAccessException exception) {
            throw BusinessException.serviceUnavailable(CandidateErrorCodes.TIKA_UNAVAILABLE,
                    "Le serveur Tika est indisponible.", exception);
        } catch (RestClientResponseException exception) {
            if (exception.getStatusCode().is4xxClientError()) {
                throw new BusinessException(HttpStatus.BAD_REQUEST, CandidateErrorCodes.TIKA_REJECTED_CV,
                        "Tika ne peut pas analyser ce fichier.", exception);
            }
            throw new BusinessException(HttpStatus.BAD_GATEWAY, CandidateErrorCodes.TIKA_FAILED,
                    "Le serveur Tika a retourne une erreur.", exception);
        }
    }
}
