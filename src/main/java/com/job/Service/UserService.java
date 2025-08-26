package com.job.Service;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.job.DTO.Request.LoginRequest;
import com.job.DTO.Request.RegisterRequest;
import com.job.DTO.Response.LoginResponse;
import com.job.DTO.Response.RegisterResponse;
import com.job.DTO.Response.UserInfo;
import com.job.Exception.UserDoesnotExist;
import com.job.Model.Role;
import com.job.Model.User;
import com.job.Repository.UserRepository;
import com.job.Security.JwtService;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService,
            AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public RegisterResponse addUser(RegisterRequest req) {

        User user = new User();
        user.setName(req.name());
        user.setUsername(req.username());
        user.setEmail(req.email());
        user.setPassword(passwordEncoder.encode(req.password()));
        user.setPhoneNumber(req.phonenumber());
        user.setRole(Role.USER);
        user.setBirthdate(req.birthdate());
        User savedUser = userRepository.save(user);
        String token = jwtService.generateToken(savedUser);
        return new RegisterResponse("New user registered.", user.getId(), token);
    }

    public UserInfo getUser(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);

        if (!optionalUser.isPresent()) {
            throw new UserDoesnotExist("id");
        }
        User user = optionalUser.get();
        return new UserInfo(user.getName(), user.getUsername(), user.getEmail(), user.getPhoneNumber(),
                user.getBirthdate());

    }

    public LoginResponse login(LoginRequest req) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password()));

        if (authentication.isAuthenticated()) {
            Optional<User> user = userRepository.findByUsername(req.username());
            if (!user.isPresent()) {
                throw new UserDoesnotExist("username");
            }
            String token = jwtService.generateToken(user.get());
            return new LoginResponse("User is successfully logged in.", token);

        } else {
            return new LoginResponse("User is not authenticated.", null);
        }
    }

}
