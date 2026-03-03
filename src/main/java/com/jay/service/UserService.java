package com.jay.service;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.jay.entity.UserEntity;
import com.jay.model.UserModel;
import com.jay.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(UserModel userModel) {

        if (userRepository.findByUsername(userModel.getUsername()).isPresent()) {
            return "User already exists";
        }

        UserEntity user = new UserEntity();
        user.setUsername(userModel.getUsername());

     
        String encodedPassword =
                passwordEncoder.encode(userModel.getPassword());

        user.setPassword(encodedPassword);

        userRepository.save(user);

        return "User Registered Successfully";
    }
    public String login(UserModel userModel) {

        Optional<UserEntity> userOpt =
                userRepository.findByUsername(userModel.getUsername());

        if (userOpt.isEmpty()) {
            return "User Not Found";
        }

        UserEntity user = userOpt.get();

       
        if (!passwordEncoder.matches(
                userModel.getPassword(),
                user.getPassword())) {

            return "Invalid Password";
        }

        return "Login Successful";
    }
}