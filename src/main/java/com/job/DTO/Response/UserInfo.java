package com.job.DTO.Response;

import java.time.LocalDate;

public record UserInfo(String name, String username, String email, String phonenumber, LocalDate birthdate) {

}
