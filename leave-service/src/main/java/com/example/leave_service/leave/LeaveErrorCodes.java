package com.example.leave_service.leave;

public final class LeaveErrorCodes {

    public static final String EMPLOYEE_ID_REQUIRED = "LEAVE_EMPLOYEE_ID_REQUIRED";
    public static final String REVIEWER_ID_REQUIRED = "LEAVE_REVIEWER_ID_REQUIRED";
    public static final String INVALID_DATE_RANGE = "LEAVE_INVALID_DATE_RANGE";
    public static final String NO_WORKING_DAYS = "LEAVE_NO_WORKING_DAYS";
    public static final String EMPLOYEE_NOT_FOUND = "LEAVE_EMPLOYEE_NOT_FOUND";
    public static final String EMPLOYEE_SERVICE_UNAVAILABLE = "EMPLOYEE_SERVICE_UNAVAILABLE";
    public static final String EMPLOYEE_VERIFICATION_FAILED = "EMPLOYEE_VERIFICATION_FAILED";
    public static final String REQUEST_NOT_FOUND = "LEAVE_REQUEST_NOT_FOUND";
    public static final String REQUEST_NOT_PENDING = "LEAVE_REQUEST_NOT_PENDING";
    public static final String INVALID_DECISION = "LEAVE_INVALID_DECISION";
    public static final String SELF_REVIEW_FORBIDDEN = "LEAVE_SELF_REVIEW_FORBIDDEN";

    private LeaveErrorCodes() {
    }
}
