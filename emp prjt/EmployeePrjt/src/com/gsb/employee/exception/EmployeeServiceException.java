package com.gsb.employee.exception;

public class EmployeeServiceException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public EmployeeServiceException() {
    }

    public EmployeeServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
