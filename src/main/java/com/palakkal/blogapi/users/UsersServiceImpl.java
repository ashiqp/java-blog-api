package com.palakkal.blogapi.users;

import com.palakkal.blogapi.users.dtos.CreateUserDTO;
import com.palakkal.blogapi.users.dtos.LoginUserDTO;
import com.palakkal.blogapi.users.dtos.UserResponseDTO;
import com.palakkal.blogapi.users.exceptions.IncorrectPasswordException;
import com.palakkal.blogapi.users.exceptions.UserNotFound;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class UsersServiceImpl implements UserService {

    private final UsersRepository usersRepository;
    private final ModelMapper modelMapper;

    public UsersServiceImpl(UsersRepository usersRepository, ModelMapper modelMapper) {
        this.usersRepository = usersRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public UserResponseDTO createUser(CreateUserDTO createUserDTO) {
        UserEntity savedUser = usersRepository.save(modelMapper.map(createUserDTO, UserEntity.class));
        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO loginUser(LoginUserDTO loginUserDTO) {
        UserEntity userEntity = usersRepository
                .findByUsername(loginUserDTO.getUsername())
                .orElseThrow(() -> new UserNotFound(loginUserDTO.getUsername()));
        if (!userEntity
                .getPassword()
                .equals(loginUserDTO.getPassword())) {
            throw new IncorrectPasswordException();
        }
        return modelMapper.map(userEntity, UserResponseDTO.class); // Placeholder return statement
    }

}
