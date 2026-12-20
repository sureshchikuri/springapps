package com.gsb.employee.exception;

public class EmployeeDaoException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public EmployeeDaoException() {
    }

    public EmployeeDaoException(String message, Throwable cause) {
        super(message, cause);
    }
}
