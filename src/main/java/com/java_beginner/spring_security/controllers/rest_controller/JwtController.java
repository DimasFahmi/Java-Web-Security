package com.java_beginner.spring_security.controllers.rest_controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java_beginner.spring_security.data_transfer_object.request.registered.RegisterRequest;
import com.java_beginner.spring_security.services.component.JwtTokenProvider;

@RestController
@RequestMapping("/jwt")
public class JwtController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody RegisterRequest req) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));

        UserDetails user = (UserDetails) auth.getPrincipal();
        String token = jwtTokenProvider.createToken(user.getUsername(),
                user.getAuthorities().stream().map(a -> a.getAuthority()).toList());

        return ResponseEntity.ok(Map.of("token", token));
    }
}
