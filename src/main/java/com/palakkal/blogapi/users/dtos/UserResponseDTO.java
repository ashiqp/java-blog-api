package com.palakkal.blogapi.users.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {
    Integer id;
    String username;
    String email;
    String bio;
    String image;
    String token;
}
