package com.job.Exception;

public class UserDoesnotExist extends RuntimeException {

    public UserDoesnotExist(String identifier) {
        super("User with this " + identifier + " doesn't exist.");
    }
}
