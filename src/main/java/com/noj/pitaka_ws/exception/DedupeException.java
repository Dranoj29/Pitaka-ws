package com.noj.pitaka_ws.exception;

public class DedupeException extends RuntimeException{

    public DedupeException(String message) {
        super(message);
    }

    public DedupeException(String message, Throwable cause) {
        super(message, cause);
    }
}
