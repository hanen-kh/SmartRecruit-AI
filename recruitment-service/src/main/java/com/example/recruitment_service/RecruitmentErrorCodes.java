package com.example.recruitment_service;

public final class RecruitmentErrorCodes {

    public static final String JOB_OFFER_NOT_FOUND = "JOB_OFFER_NOT_FOUND";
    public static final String JOB_OFFER_NOT_DRAFT = "JOB_OFFER_NOT_DRAFT";
    public static final String JOB_OFFER_NOT_PUBLISHED = "JOB_OFFER_NOT_PUBLISHED";
    public static final String JOB_OFFER_DEADLINE_PASSED = "JOB_OFFER_DEADLINE_PASSED";
    public static final String JOB_OFFER_INVALID_SALARY_RANGE = "JOB_OFFER_INVALID_SALARY_RANGE";
    public static final String JOB_OFFER_CURRENCY_REQUIRED = "JOB_OFFER_CURRENCY_REQUIRED";
    public static final String JOB_OFFER_CREATOR_REQUIRED = "JOB_OFFER_CREATOR_REQUIRED";
    public static final String JOB_APPLICATION_OFFER_NOT_FOUND = "JOB_APPLICATION_OFFER_NOT_FOUND";
    public static final String JOB_APPLICATION_OFFER_CLOSED = "JOB_APPLICATION_OFFER_CLOSED";
    public static final String JOB_APPLICATION_ALREADY_EXISTS = "JOB_APPLICATION_ALREADY_EXISTS";
    public static final String JOB_APPLICATION_NOT_FOUND = "JOB_APPLICATION_NOT_FOUND";
    public static final String JOB_APPLICATION_WITHDRAWAL_FORBIDDEN = "JOB_APPLICATION_WITHDRAWAL_FORBIDDEN";
    public static final String JOB_APPLICATION_INVALID_TRANSITION = "JOB_APPLICATION_INVALID_TRANSITION";
    public static final String JOB_APPLICATION_STAFF_ONLY = "JOB_APPLICATION_STAFF_ONLY";

    private RecruitmentErrorCodes() {
    }
}
