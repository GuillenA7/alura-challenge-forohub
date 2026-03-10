package com.alura.forohub.exceptions;

public class DuplicateException extends RuntimeException {
    public DuplicateException(String message){
        super(message);
    }
}
