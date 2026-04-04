package com.publicacoes.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.publicacoes.commons.FileUtils;
import com.publicacoes.dto.request.PostCreateRequest;
import com.publicacoes.dto.response.PostResponse;
import com.publicacoes.service.CommentService;
import com.publicacoes.service.PostService;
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

import static org.mockito.ArgumentMatchers.any;

@WebMvcTest(PostController.class)
@Import(FileUtils.class)
@DisplayName("Tests for Post Controller")
class PostControllerTest {

    private static final String URL = "/posts";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FileUtils fileUtils;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PostService postService;

    @MockBean
    private CommentService commentService;

    @Test
    @DisplayName("GET /posts/{id} returns post when successful")
    void findById_ReturnsPost_WhenSuccessful() throws Exception {
        // Arrange
        long postId = 1L;
        PostResponse postResponse = new PostResponse();
        postResponse.setId(postId);
        postResponse.setUserId(1L);
        postResponse.setText("This is a test post.");
        postResponse.setArchived(false);

        BDDMockito.given(postService.getPostById(postId)).willReturn(postResponse);

        var expectedResponseJson = fileUtils.readResourceFile("post/get-post-by-id-200.json");

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get(URL + "/{id}", postId))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(expectedResponseJson));
    }

    @Test
    @DisplayName("POST /posts creates a new post when successful")
    void createPost_CreatesPost_WhenSuccessful() throws Exception {
        // Arrange
        var requestJson = fileUtils.readResourceFile("post/post-request-post-201.json");
        var expectedResponseJson = fileUtils.readResourceFile("post/post-response-post-201.json");

        PostResponse postResponse = objectMapper.readValue(expectedResponseJson, PostResponse.class);

        BDDMockito.given(postService.createPost(any(PostCreateRequest.class))).willReturn(postResponse);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(expectedResponseJson));
    }

    @Test
    @DisplayName("PATCH /posts/{id}/archive archives a post when successful")
    void archivePost_ArchivesPost_WhenSuccessful() throws Exception {
        // Arrange
        long postId = 1L;
        PostResponse postResponse = new PostResponse();
        postResponse.setId(postId);
        postResponse.setUserId(1L);
        postResponse.setText("This is a test post.");
        postResponse.setArchived(true); // Should be archived after the call

        BDDMockito.given(postService.archivePost(postId)).willReturn(postResponse);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.patch(URL + "/{id}/archive", postId))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(objectMapper.writeValueAsString(postResponse)));
    }
}
