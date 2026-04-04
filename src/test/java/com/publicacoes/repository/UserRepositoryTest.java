package com.publicacoes.repository;

import com.publicacoes.commons.UserUtils;
import com.publicacoes.domain.User;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Tests for User Repository (In-Memory)")
class UserRepositoryTest {

    @InjectMocks
    private UserRepository userRepository;

    @Mock
    private UserData userData;

    @InjectMocks
    private UserUtils userUtils;

    private List<User> userList;

    @BeforeEach
    void init() {
        userList = userUtils.newUserList();
    }

    @Test
    @DisplayName("findAll returns list of users")
    @Order(1)
    void findAll_ReturnsListOfUsers_WhenSuccessful() {
        // Arrange
        BDDMockito.when(userData.getUsers()).thenReturn(userList);

        // Act
        List<User> users = userRepository.findAll();

        // Assert
        assertThat(users).isNotNull().hasSameElementsAs(userList);
    }

    @Test
    @DisplayName("findById returns user when id exists")
    @Order(2)
    void findById_ReturnsUser_WhenIdExists() {
        // Arrange
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        User expectedUser = userList.getFirst();

        // Act
        var userOptional = userRepository.findById(expectedUser.getId());

        // Assert
        assertThat(userOptional).isPresent().contains(expectedUser);
    }

    @Test
    @DisplayName("save creates a new user")
    @Order(3)
    void save_CreatesUser_WhenSuccessful() {
        // Arrange
        BDDMockito.when(userData.getUsers()).thenReturn(new ArrayList<>()); // Start with an empty list
        BDDMockito.when(userData.getSequence()).thenReturn(new java.util.concurrent.atomic.AtomicLong(100));

        User userToSave = User.builder().username("newUser").build();

        // Act
        User savedUser = userRepository.save(userToSave);

        // Assert
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getUsername()).isEqualTo(userToSave.getUsername());
    }

    @Test
    @DisplayName("delete removes a user")
    @Order(4)
    void delete_RemovesUser_WhenSuccessful() {
        // Arrange
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        User userToDelete = userList.getFirst();

        // Act
        userRepository.delete(userToDelete);

        // Assert
        assertThat(userList).doesNotContain(userToDelete);
    }
}
