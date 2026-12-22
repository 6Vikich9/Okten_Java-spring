package com.example.carsapi.exceptions;

public class InvalidPhotoException extends RuntimeException
{
    public InvalidPhotoException(String message)
    {
        super(message);
    }
}

