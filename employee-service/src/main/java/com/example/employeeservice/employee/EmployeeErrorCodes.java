package com.example.employeeservice.employee;

public final class EmployeeErrorCodes {

    public static final String ID_ALREADY_EXISTS = "EMPLOYEE_ID_ALREADY_EXISTS";
    public static final String ID_REQUIRED = "EMPLOYEE_ID_REQUIRED";
    public static final String NOT_FOUND = "EMPLOYEE_NOT_FOUND";
    public static final String EMAIL_ALREADY_EXISTS = "EMPLOYEE_EMAIL_ALREADY_EXISTS";
    public static final String ROLE_ASSIGNMENT_FORBIDDEN = "EMPLOYEE_ROLE_ASSIGNMENT_FORBIDDEN";
    public static final String KEYCLOAK_ROLE_INVALID = "EMPLOYEE_KEYCLOAK_ROLE_INVALID";
    public static final String KEYCLOAK_USER_ALREADY_EXISTS = "EMPLOYEE_KEYCLOAK_USER_ALREADY_EXISTS";
    public static final String KEYCLOAK_CREATE_FAILED = "EMPLOYEE_KEYCLOAK_CREATE_FAILED";
    public static final String KEYCLOAK_UNAVAILABLE = "EMPLOYEE_KEYCLOAK_UNAVAILABLE";

    private EmployeeErrorCodes() {
    }
}
