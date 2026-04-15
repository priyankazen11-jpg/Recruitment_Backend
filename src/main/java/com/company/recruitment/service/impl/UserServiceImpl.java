package com.company.recruitment.service.impl;

import com.company.recruitment.dto.PageResponse;
import com.company.recruitment.dto.RegisterRequest;
import com.company.recruitment.dto.UserDto;
import com.company.recruitment.dto.UserUpdateRequest;
import com.company.recruitment.entity.CandidateProfile;
import com.company.recruitment.entity.RecruiterProfile;
import com.company.recruitment.entity.Role;
import com.company.recruitment.entity.User;
import com.company.recruitment.enums.ERole;
import com.company.recruitment.exception.BadRequestException;
import com.company.recruitment.exception.DuplicateResourceException;
import com.company.recruitment.exception.ResourceNotFoundException;
import com.company.recruitment.mapper.UserMapper;
import com.company.recruitment.repository.CandidateProfileRepository;
import com.company.recruitment.repository.RecruiterProfileRepository;
import com.company.recruitment.repository.RoleRepository;
import com.company.recruitment.repository.UserRepository;
import com.company.recruitment.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final CandidateProfileRepository candidateProfileRepository;
    private final RecruiterProfileRepository recruiterProfileRepository;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserById(UUID id) {
        log.info("Fetching user by id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        return userMapper.toDto(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserByEmail(String email) {
        log.info("Fetching user by email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        return userMapper.toDto(user);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<UserDto> getAllUsers(int page, int size, String sortBy, String direction) {
        log.info("Fetching all users - page: {}, size: {}, sortBy: {}, direction: {}", page, size, sortBy, direction);

        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Page<User> userPage = userRepository.findAll(PageRequest.of(page, size, sort));

        List<UserDto> content = userPage.getContent().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());

        return toPageResponse(userPage, content);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<UserDto> getUsersByRole(String role, int page, int size) {
        log.info("Fetching users by role: {} - page: {}, size: {}", role, page, size);

        ERole eRole = ERole.valueOf(role.toUpperCase().startsWith("ROLE_") ? role.toUpperCase() : "ROLE_" + role.toUpperCase());

        Page<User> userPage = userRepository.findByRoles_Name(
                eRole,
                PageRequest.of(page, size, Sort.by("createdAt").descending())
        );

        List<UserDto> content = userPage.getContent().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());

        return toPageResponse(userPage, content);
    }

    @Override
    public UserDto createUser(RegisterRequest request) {
        log.info("Creating user with email: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("User with email " + request.getEmail() + " already exists");
        }

        ERole roleName = resolveRole(request.getRole());
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleName));

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .active(true)
                .emailVerified(true)
                .roles(Set.of(role))
                .build();

        user = userRepository.save(user);
        createProfileIfNeeded(user, roleName);

        log.info("User created successfully with id: {}", user.getId());
        return userMapper.toDto(user);
    }

    @Override
    public UserDto updateUser(UUID id, UserUpdateRequest request) {
        log.info("Updating user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (request.getFirstName() != null) {
            user.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            user.setLastName(request.getLastName());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if (request.getActive() != null) {
            user.setActive(request.getActive());
        }

        user = userRepository.save(user);
        log.info("User updated successfully with id: {}", id);

        return userMapper.toDto(user);
    }

    @Override
    public void deactivateUser(UUID id) {
        log.info("Deactivating user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setActive(false);
        userRepository.save(user);

        log.info("User deactivated successfully with id: {}", id);
    }

    @Override
    public void activateUser(UUID id) {
        log.info("Activating user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setActive(true);
        userRepository.save(user);

        log.info("User activated successfully with id: {}", id);
    }

    private <T> PageResponse<T> toPageResponse(Page<?> page, List<T> content) {
        return PageResponse.<T>builder()
                .content(content)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }

    private ERole resolveRole(String role) {
        if (role == null || role.isBlank()) {
            return ERole.ROLE_CANDIDATE;
        }

        String normalized = role.trim().toUpperCase();
        if (!normalized.startsWith("ROLE_")) {
            normalized = "ROLE_" + normalized;
        }

        try {
            return ERole.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException("Invalid role: " + role);
        }
    }

    private void createProfileIfNeeded(User user, ERole roleName) {
        if (roleName == ERole.ROLE_CANDIDATE) {
            CandidateProfile profile = CandidateProfile.builder()
                    .user(user)
                    .build();
            candidateProfileRepository.save(profile);
        } else if (roleName == ERole.ROLE_RECRUITER) {
            RecruiterProfile profile = RecruiterProfile.builder()
                    .user(user)
                    .build();
            recruiterProfileRepository.save(profile);
        }
    }
}
