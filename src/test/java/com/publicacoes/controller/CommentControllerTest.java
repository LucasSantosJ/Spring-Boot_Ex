package com.publicacoes.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.publicacoes.commons.FileUtils;
import com.publicacoes.dto.request.CommentCreateRequest;
import com.publicacoes.dto.response.CommentResponse;
import com.publicacoes.service.CommentService;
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
import static org.mockito.Mockito.doNothing;

@WebMvcTest(CommentController.class)
@Import(FileUtils.class)
@DisplayName("Tests for Comment Controller")
class CommentControllerTest {

    private static final String URL = "/comments";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FileUtils fileUtils;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CommentService commentService;

    @Test
    @DisplayName("POST /comments creates a new comment when successful")
    void createComment_CreatesComment_WhenSuccessful() throws Exception {
        // Arrange
        var requestJson = fileUtils.readResourceFile("comment/post-request-comment-201.json");
        var expectedResponseJson = fileUtils.readResourceFile("comment/post-response-comment-201.json");

        CommentResponse commentResponse = objectMapper.readValue(expectedResponseJson, CommentResponse.class);

        BDDMockito.given(commentService.createComment(any(CommentCreateRequest.class))).willReturn(commentResponse);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(expectedResponseJson));
    }

    @Test
    @DisplayName("DELETE /comments/{id} removes comment when successful")
    void deleteComment_RemovesComment_WhenSuccessful() throws Exception {
        // Arrange
        long commentId = 1L;
        doNothing().when(commentService).deleteComment(commentId);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", commentId))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
