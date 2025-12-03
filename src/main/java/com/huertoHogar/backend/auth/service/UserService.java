package com.huertoHogar.backend.auth.service;

import com.huertoHogar.backend.auth.dto.UserResponse;
import com.huertoHogar.backend.auth.dto.UserUpdate;
import com.huertoHogar.backend.auth.model.entity.User;
import com.huertoHogar.backend.auth.repository.UserRepository;
import com.huertoHogar.backend.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserResponse> findAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UserResponse findUserById(Long id) {
        User user = findUserEntityById(id);
        return mapToResponse(user);
    }

    public UserResponse updateUser(Long id, UserUpdate userUpdate) {
        User user = findUserEntityById(id);

        user.setCompleteName(userUpdate.completeName());

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario con ID " + id + " no encontrado");
        }
        userRepository.deleteById(id);
    }

    private User findUserEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con ID " + id + " no encontrado"));
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getCompleteName(),
                user.getEmail()
        );
    }
}