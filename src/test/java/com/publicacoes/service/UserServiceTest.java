package com.publicacoes.service;

import com.publicacoes.domain.User;
import com.publicacoes.dto.request.UserCreateRequest;
import com.publicacoes.dto.response.UserResponse;
import com.publicacoes.mapper.UserMapper;
import com.publicacoes.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests for User Service")
class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    private User user;
    private UserResponse userResponse;
    private UserCreateRequest userCreateRequest;

    @BeforeEach
    void setUp() {
        user = User.builder().id(1L).username("testuser").name("Test User").build();
        userResponse = new UserResponse();
        userResponse.setId(1L);
        userResponse.setUsername("testuser");

        userCreateRequest = new UserCreateRequest();
        userCreateRequest.setUsername("testuser");
    }

    @Test
    @DisplayName("getUserById returns UserResponse when successful")
    void getUserById_ReturnsUserResponse_WhenSuccessful() {
        // Arrange
        given(userRepository.findById(1L)).willReturn(Optional.of(user));
        given(userMapper.toResponse(user)).willReturn(userResponse);

        // Act
        UserResponse foundUser = userService.getUserById(1L);

        // Assert
        assertThat(foundUser).isNotNull().isEqualTo(userResponse);
    }

    @Test
    @DisplayName("getUserById throws ResponseStatusException when user is not found")
    void getUserById_ThrowsException_WhenUserNotFound() {
        // Arrange
        given(userRepository.findById(99L)).willReturn(Optional.empty());

        // Act & Assert
        assertThatExceptionOfType(ResponseStatusException.class)
                .isThrownBy(() -> userService.getUserById(99L))
                .withMessageContaining("User not found");
    }

    @Test
    @DisplayName("createUser returns UserResponse when successful")
    void createUser_ReturnsUserResponse_WhenSuccessful() {
        // Arrange
        given(userMapper.toEntity(any(UserCreateRequest.class))).willReturn(user);
        given(userRepository.save(any(User.class))).willReturn(user);
        given(userMapper.toResponse(any(User.class))).willReturn(userResponse);

        // Act
        UserResponse createdUser = userService.createUser(userCreateRequest);

        // Assert
        assertThat(createdUser).isNotNull().isEqualTo(userResponse);
    }

    @Test
    @DisplayName("deleteUser removes user when successful")
    void deleteUser_RemovesUser_WhenSuccessful() {
        // Arrange
        given(userRepository.findById(1L)).willReturn(Optional.of(user));

        // Act
        userService.deleteUser(1L);

        // Assert
        then(userRepository).should().delete(user);
    }

    @Test
    @DisplayName("deleteUser throws ResponseStatusException when user is not found")
    void deleteUser_ThrowsException_WhenUserNotFound() {
        // Arrange
        given(userRepository.findById(99L)).willReturn(Optional.empty());

        // Act & Assert
        assertThatExceptionOfType(ResponseStatusException.class)
                .isThrownBy(() -> userService.deleteUser(99L));
        then(userRepository).shouldHaveNoMoreInteractions();
    }
}
