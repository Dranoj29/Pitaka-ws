package com.noj.pitaka_ws.model.response;

import org.springframework.http.HttpStatus;

public class ResponseBody extends DefaultResponse{
    private Object details;

    public ResponseBody(Object details) {
        this.details = details;
    }

    public ResponseBody(String message, Object details) {
        super(message);
        this.details = details;
    }

    public Object getDetails() {
        return details;
    }

    public void setDetails(Object details) {
        this.details = details;
    }
}
