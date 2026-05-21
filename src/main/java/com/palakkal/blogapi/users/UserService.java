package com.palakkal.blogapi.users;

import com.palakkal.blogapi.security.AuthType;
import com.palakkal.blogapi.users.dtos.CreateUserDTO;
import com.palakkal.blogapi.users.dtos.LoginUserDTO;
import com.palakkal.blogapi.users.dtos.UserResponseDTO;

public interface UserService {

    UserResponseDTO createUser(CreateUserDTO createUserDTO);

    UserResponseDTO loginUser(LoginUserDTO loginUserDTO, AuthType authType);
}
