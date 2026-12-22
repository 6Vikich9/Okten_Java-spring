package com.example.carsapi.services;

import com.example.carsapi.dao.UserDAO;
import com.example.carsapi.dto.AuthRequest;
import com.example.carsapi.dto.TokenPair;
import com.example.carsapi.exceptions.UsernameTakenException;
import com.example.carsapi.models.Role;
import com.example.carsapi.models.User;
import com.example.carsapi.security.JwtService;
import io.jsonwebtoken.JwtException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserDAO userDAO;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserDAO userDAO, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userDAO = userDAO;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public TokenPair register(AuthRequest request) {
        if (userDAO.existsByUsername(request.username())) {
            throw new UsernameTakenException(request.username());
        }
        User user = new User(request.username(),
                passwordEncoder.encode(request.password()), Role.USER);
        return issueTokens(user);
    }

    public TokenPair login(AuthRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.username(), request.password()));
        return issueTokens(userDAO.findByUsername(request.username()).orElseThrow());
    }

    public TokenPair refresh(String refreshToken) {
        String username;
        try {
            username = jwtService.usernameFromRefresh(refreshToken);
        } catch (JwtException e) {
            throw new BadCredentialsException("Invalid refresh token");
        }

        User user = userDAO.findByUsername(username)
                .filter(u -> refreshToken.equals(u.getRefreshToken()))
                .orElseThrow(() -> new BadCredentialsException("Invalid refresh token"));
        return issueTokens(user);
    }

    private TokenPair issueTokens(User user) {
        TokenPair tokens = new TokenPair(
                jwtService.createAccessToken(user.getUsername()),
                jwtService.createRefreshToken(user.getUsername()));
        user.setRefreshToken(tokens.refreshToken());
        userDAO.save(user);
        return tokens;
    }
}

