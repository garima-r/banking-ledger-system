package com.garima.banking.dto;

import java.util.List;

public class ErrorResponse {
    private String message;
    private int status;
    private List<String> errors;

    public ErrorResponse(String message, int status, List<String> errors){
        this.message = message;
        this.status = status;
        this.errors = errors;
    }

    public String getMessage(){
        return message;
    }

    public int getStatus(){
        return status;
    }

    public List<String> getErrors(){
        return errors;
    }
}
