package com.example.carsapi.exceptions;

public class UsernameTakenException extends RuntimeException
{

    public UsernameTakenException(String username)
    {
        super("Username " + username + " is already taken");
    }
}

