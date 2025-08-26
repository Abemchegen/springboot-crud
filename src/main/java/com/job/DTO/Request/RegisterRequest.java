package com.job.DTO.Request;

import java.time.LocalDate;

public record RegisterRequest(String name, String username, String email, String phonenumber, LocalDate birthdate,
        String password) {

}
