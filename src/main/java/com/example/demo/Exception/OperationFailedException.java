package com.example.demo.Exception;

public class OperationFailedException extends RuntimeException {
    private final String operation;


    public OperationFailedException(String operation,String message) {
        super(message);
        this.operation = operation;
    }
    public String getOperation(){ return operation;}



}
