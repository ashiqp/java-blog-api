package com.palakkal.blogapi.users;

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

    public UsersServiceImpl(UsersRepository usersRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponseDTO createUser(CreateUserDTO createUserDTO) {
        UserEntity entity = modelMapper.map(createUserDTO, UserEntity.class);
        entity.setPassword(passwordEncoder.encode(createUserDTO.getPassword()));
        UserEntity savedUser = usersRepository.save(entity);
        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO loginUser(LoginUserDTO loginUserDTO) {
        UserEntity userEntity = usersRepository
                .findByUsername(loginUserDTO.getUsername())
                .orElseThrow(() -> new UserNotFound(loginUserDTO.getUsername()));
        if (!passwordEncoder.matches(loginUserDTO.getPassword(), userEntity.getPassword())) {
            throw new IncorrectPasswordException();
        }
        return modelMapper.map(userEntity, UserResponseDTO.class); // Placeholder return statement
    }

}
