package com.example.candidateservice.candidate;

public final class CandidateErrorCodes {

    public static final String ID_REQUIRED = "CANDIDATE_ID_REQUIRED";
    public static final String PROFILE_ALREADY_EXISTS = "CANDIDATE_PROFILE_ALREADY_EXISTS";
    public static final String PROFILE_NOT_FOUND = "CANDIDATE_PROFILE_NOT_FOUND";
    public static final String EMAIL_ALREADY_EXISTS = "CANDIDATE_EMAIL_ALREADY_EXISTS";
    public static final String INVALID_PROFILE = "CANDIDATE_INVALID_PROFILE";
    public static final String CV_REQUIRED = "CANDIDATE_CV_REQUIRED";
    public static final String INVALID_CV_FORMAT = "CANDIDATE_INVALID_CV_FORMAT";
    public static final String INVALID_FILE_PATH = "CANDIDATE_INVALID_FILE_PATH";
    public static final String CV_STORAGE_FAILED = "CANDIDATE_CV_STORAGE_FAILED";
    public static final String CV_NOT_FOUND = "CANDIDATE_CV_NOT_FOUND";
    public static final String TIKA_UNAVAILABLE = "TIKA_UNAVAILABLE";
    public static final String TIKA_REJECTED_CV = "TIKA_REJECTED_CV";
    public static final String TIKA_FAILED = "TIKA_FAILED";
    public static final String CV_REQUIRED_FOR_ANALYSIS = "CANDIDATE_CV_REQUIRED_FOR_ANALYSIS";
    public static final String CV_TEXT_EMPTY = "CANDIDATE_CV_TEXT_EMPTY";
    public static final String CV_EXTRACTION_FAILED = "CANDIDATE_CV_EXTRACTION_FAILED";
    public static final String PROFILE_ACCESS_FORBIDDEN = "CANDIDATE_PROFILE_ACCESS_FORBIDDEN";
    public static final String KEYCLOAK_ROLE_INVALID = "CANDIDATE_KEYCLOAK_ROLE_INVALID";
    public static final String KEYCLOAK_USER_ALREADY_EXISTS = "CANDIDATE_KEYCLOAK_USER_ALREADY_EXISTS";
    public static final String KEYCLOAK_CREATE_FAILED = "CANDIDATE_KEYCLOAK_CREATE_FAILED";
    public static final String KEYCLOAK_UNAVAILABLE = "CANDIDATE_KEYCLOAK_UNAVAILABLE";

    private CandidateErrorCodes() {
    }
}
