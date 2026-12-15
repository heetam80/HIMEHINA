package com.example.himehinaapi.exception;

public class LoginArgumentNotValidException extends RuntimeException{
    public LoginArgumentNotValidException(String message) {
        super(message);
    }
}