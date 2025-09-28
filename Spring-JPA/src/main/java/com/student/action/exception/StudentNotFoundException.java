package com.student.action.exception;

public class StudentNotFoundException extends   RuntimeException{
    public StudentNotFoundException(String message){
        super(message);
    }
}
