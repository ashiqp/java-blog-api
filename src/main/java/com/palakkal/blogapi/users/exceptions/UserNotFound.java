package com.palakkal.blogapi.users.exceptions;

public class UserNotFound extends IllegalArgumentException {

    public UserNotFound() {
        super("user not found");
    }

    public UserNotFound(Integer id) {
        super("User with id: " + id + "not found");
    }

    public UserNotFound(String username) {
        super("User with username: " + username + "not found");
    }
}
