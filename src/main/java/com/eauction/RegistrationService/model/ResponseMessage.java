package com.eauction.RegistrationService.model;

import lombok.Data;

@Data
public class ResponseMessage {
    public static final long NO_ERROR = 200;
    private String message;
    private String status;
    private Object data;
    private long errorCode;


    public ResponseMessage() {
        setErrorCode(NO_ERROR);
    }

}
