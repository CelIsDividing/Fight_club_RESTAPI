package com.ergela.fighterservice.exception;

public class FighterNotFoundException extends RuntimeException {
    
    public FighterNotFoundException(String message) {
        super(message);
    }
    
    public FighterNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
