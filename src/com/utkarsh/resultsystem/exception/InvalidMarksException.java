package com.utkarsh.resultsystem.exception;

public class InvalidMarksException extends Exception {
    private final int invalidValue;

    public InvalidMarksException(int value) {
        super("Marks must be 0-100, got: " + value);
        this.invalidValue = value;
    }

    public InvalidMarksException(int value, Throwable cause) {
        super("Marks must be 0-100, got: " + value, cause);
        this.invalidValue = value;
    }

    public int getInvalidValue() { return invalidValue; }
}
