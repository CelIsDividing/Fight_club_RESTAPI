package com.ergela.fightservice.exception;

public class FightNotFoundException extends RuntimeException {
    
    public FightNotFoundException(String message) {
        super(message);
    }
    
    public FightNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
