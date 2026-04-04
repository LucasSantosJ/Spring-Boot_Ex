package com.publicacoes.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.publicacoes.commons.FileUtils;
import com.publicacoes.dto.request.UserCreateRequest;
import com.publicacoes.dto.response.PostResponse;
import com.publicacoes.dto.response.UserResponse;
import com.publicacoes.service.CommentService;
import com.publicacoes.service.PostService;
import com.publicacoes.service.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;

@WebMvcTest(UserController.class)
@Import(FileUtils.class) // Import FileUtils to be available in the test context
@DisplayName("Tests for User Controller")
class UserControllerTest {

    private static final String URL = "/users";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FileUtils fileUtils;

    @Autowired
    private ObjectMapper objectMapper; // For converting objects to JSON strings

    @MockBean
    private UserService userService;

    @MockBean
    private PostService postService;

    @MockBean
    private CommentService commentService;

    @Test
    @DisplayName("GET /users/{id} returns user when successful")
    void findById_ReturnsUser_WhenSuccessful() throws Exception {
        // Arrange
        long userId = 1L;
        UserResponse userResponse = new UserResponse();
        userResponse.setId(userId);
        userResponse.setUsername("lucas");
        userResponse.setName("Lucas");
        userResponse.setEmail("lucas@test.com");
        userResponse.setBiography("Dev");

        BDDMockito.given(userService.getUserById(userId)).willReturn(userResponse);

        var expectedResponseJson = fileUtils.readResourceFile("user/get-user-by-id-200.json");

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get(URL + "/{id}", userId))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(expectedResponseJson));
    }

    @Test
    @DisplayName("GET /users/{id} returns 404 when user not found")
    void findById_ReturnsNotFound_WhenUserIsNotFound() throws Exception {
        // Arrange
        long userId = 99L;
        BDDMockito.given(userService.getUserById(userId))
                .willThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get(URL + "/{id}", userId))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    @DisplayName("POST /users creates a new user when successful")
    void createUser_CreatesUser_WhenSuccessful() throws Exception {
        // Arrange
        var requestJson = fileUtils.readResourceFile("user/post-request-user-201.json");
        var expectedResponseJson = fileUtils.readResourceFile("user/post-response-user-201.json");

        UserResponse userResponse = objectMapper.readValue(expectedResponseJson, UserResponse.class);

        BDDMockito.given(userService.createUser(any(UserCreateRequest.class))).willReturn(userResponse);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk()) // Should be 201 Created, but createUser returns UserResponse, so it's 200 OK
                .andExpect(MockMvcResultMatchers.content().json(expectedResponseJson));
    }

    @Test
    @DisplayName("DELETE /users/{id} removes user when successful")
    void deleteUser_RemovesUser_WhenSuccessful() throws Exception {
        // Arrange
        long userId = 1L;
        doNothing().when(userService).deleteUser(userId);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", userId))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    @DisplayName("GET /users/{id}/posts returns list of posts when successful")
    void getPublicPostsByUserId_ReturnsListOfPosts_WhenSuccessful() throws Exception {
        // Arrange
        long userId = 1L;
        PostResponse postResponse = new PostResponse();
        postResponse.setId(1L);
        postResponse.setUserId(userId);
        postResponse.setText("This is a test post.");
        postResponse.setArchived(false);

        BDDMockito.given(postService.getPublicPostsByUserId(userId)).willReturn(Collections.singletonList(postResponse));

        var expectedResponseJson = fileUtils.readResourceFile("user/get-user-posts-200.json");

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get(URL + "/{id}/posts", userId))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(expectedResponseJson));
    }
}
