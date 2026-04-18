package com.example.chatdemo.services.impl;

import com.example.chatdemo.DTO.AuthLoginRequest;
import com.example.chatdemo.DTO.AuthRegisterRequest;
import com.example.chatdemo.DTO.AuthResponse;
import com.example.chatdemo.DTO.UserDTO;
import com.example.chatdemo.mapper.UserMapper;
import com.example.chatdemo.model.Role;
import com.example.chatdemo.model.User;
import com.example.chatdemo.repository.RoleRepository;
import com.example.chatdemo.repository.UserRepository;
import com.example.chatdemo.services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Set;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Service
public class AuthServiceImpl implements AuthService {
    private static final String DEFAULT_ROLE = "USER";
    private static final String SECURITY_CONTEXT_KEY = "SPRING_SECURITY_CONTEXT";

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           UserMapper userMapper,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @Override
    @Transactional
    public AuthResponse register(AuthRegisterRequest request) {
        validateRegistrationRequest(request);

        if (userRepository.findByUsername(request.getUsername().trim()).isPresent()) {
            throw new ResponseStatusException(BAD_REQUEST, "Username already exists");
        }

        if (userRepository.findByEmail(request.getEmail().trim()).isPresent()) {
            throw new ResponseStatusException(BAD_REQUEST, "Email already exists");
        }

        Role userRole = roleRepository.findByName(DEFAULT_ROLE);
        if (userRole == null) {
            userRole = new Role();
            userRole.setName(DEFAULT_ROLE);
            userRole = roleRepository.save(userRole);
        }

        User user = new User();
        user.setUsername(request.getUsername().trim());
        user.setEmail(request.getEmail().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Set.of(userRole));

        User savedUser = userRepository.save(user);
        UserDTO userDTO = userMapper.toDTO(savedUser);
        return new AuthResponse("Register successful", userDTO);
    }

    @Override
    public AuthResponse login(AuthLoginRequest request, HttpServletRequest httpServletRequest) {
        if (isBlank(request.getUsername()) || isBlank(request.getPassword())) {
            throw new ResponseStatusException(BAD_REQUEST, "Username and password are required");
        }

        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(
                        request.getUsername().trim(),
                        request.getPassword()
                )
        );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);

        HttpSession session = httpServletRequest.getSession(true);
        session.setAttribute(SECURITY_CONTEXT_KEY, context);

        User user = userRepository.findByUsername(request.getUsername().trim())
                .orElseThrow(() -> new ResponseStatusException(BAD_REQUEST, "Invalid username or password"));

        return new AuthResponse("Login successful", userMapper.toDTO(user));
    }

    private void validateRegistrationRequest(AuthRegisterRequest request) {
        if (request == null
                || isBlank(request.getUsername())
                || isBlank(request.getEmail())
                || isBlank(request.getPassword())) {
            throw new ResponseStatusException(BAD_REQUEST, "Username, email and password are required");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
