package com.palakkal.blogapi.users;

import com.palakkal.blogapi.security.AuthType;
import com.palakkal.blogapi.security.authtoken.AuthTokenService;
import com.palakkal.blogapi.security.jwt.JWTService;
import com.palakkal.blogapi.users.dtos.CreateUserDTO;
import com.palakkal.blogapi.users.dtos.LoginUserDTO;
import com.palakkal.blogapi.users.dtos.UserResponseDTO;
import com.palakkal.blogapi.users.exceptions.IncorrectPasswordException;
import com.palakkal.blogapi.users.exceptions.UserNotFound;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersServiceImpl implements UserService {

    private final UsersRepository usersRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    private final AuthTokenService authTokenService;

    public UsersServiceImpl(UsersRepository usersRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder,
            JWTService jwtService, AuthTokenService authTokenService) {
        this.usersRepository = usersRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authTokenService = authTokenService;
    }

    @Override
    public UserResponseDTO createUser(CreateUserDTO createUserDTO) {
        UserEntity entity = modelMapper.map(createUserDTO, UserEntity.class);
        entity.setPassword(passwordEncoder.encode(createUserDTO.getPassword()));
        UserEntity savedUser = usersRepository.save(entity);

        UserResponseDTO responseDTO = modelMapper.map(savedUser, UserResponseDTO.class);
        responseDTO.setToken(jwtService.createJWT(responseDTO.getId()));
        return responseDTO;
    }

    @Override
    public UserResponseDTO loginUser(LoginUserDTO loginUserDTO, AuthType authType) {
        UserEntity userEntity = usersRepository
                .findByUsername(loginUserDTO.getUsername())
                .orElseThrow(() -> new UserNotFound(loginUserDTO.getUsername()));
        if (!passwordEncoder.matches(loginUserDTO.getPassword(), userEntity.getPassword())) {
            throw new IncorrectPasswordException();
        }
        UserResponseDTO response = modelMapper.map(userEntity, UserResponseDTO.class);
        switch (authType) {
            case AUTH_TOKEN -> response.setToken(authTokenService
                    .createAuthToken(userEntity)
                    .toString());
            case JWT -> response.setToken(jwtService.createJWT(response.getId()));
        }
        return response;
    }

}
