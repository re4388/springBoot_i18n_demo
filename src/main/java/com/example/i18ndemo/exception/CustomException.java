package com.example.i18ndemo.exception;

public class CustomException extends RuntimeException {
    private final String messageKey;
    private final Object[] args;

    public CustomException(String messageKey, Object... args) {
        this.messageKey = messageKey;
        this.args = args;
    }

    public String getMessageKey() {
        return messageKey;
    }

    public Object[] getArgs() {
        return args;
    }
}
