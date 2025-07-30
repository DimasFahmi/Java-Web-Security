package com.java_beginner.spring_security.services.implementation;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.java_beginner.spring_security.data_transfer_object.request.registered.RegisterRequest;
import com.java_beginner.spring_security.entity.Role;
import com.java_beginner.spring_security.entity.User;
import com.java_beginner.spring_security.repository.RoleRepository;
import com.java_beginner.spring_security.repository.UserRepository;
import com.java_beginner.spring_security.services.interfacing.UserService;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerUser(RegisterRequest request) {
        if (userRepo.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username sudah terdaftar");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);

        Role roleUser = roleRepo.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role 'ROLE_USER' belum ada"));

        user.setRoles(Set.of(roleUser));
        userRepo.save(user);
    }
}
