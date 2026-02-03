package com.example.kcmitapp.apicall.entity.reqiest;

public class CreateUserResponse {
    private String httpStatus;
    private String message;
    private int code;
    private String timestamp;
    private boolean asyncRequest;

    // Getters & Setters
    public String getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(String httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isAsyncRequest() {
        return asyncRequest;
    }

    public void setAsyncRequest(boolean asyncRequest) {
        this.asyncRequest = asyncRequest;
    }
}
