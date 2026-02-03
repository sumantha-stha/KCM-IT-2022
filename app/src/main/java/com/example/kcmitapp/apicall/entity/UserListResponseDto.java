package com.example.kcmitapp.apicall.entity;

import java.util.List;

public class UserListResponseDto {

    private String httpStatus;
    private String message;
    private int code;
    private List<UserDto> data;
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

    public List<UserDto> getData() {
        return data;
    }

    public void setData(List<UserDto> data) {
        this.data = data;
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

