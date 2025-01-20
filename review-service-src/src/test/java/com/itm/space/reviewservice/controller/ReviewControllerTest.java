package com.itm.space.reviewservice.controller;

import com.github.database.rider.core.api.dataset.DataSet;
import com.itm.space.reviewservice.BaseIntegrationTest;
import lombok.SneakyThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ReviewControllerTest extends BaseIntegrationTest {

    @Test
    @DisplayName("Получение ревью с ролью STUDENT, передан статус, ожидается 200")
    @DataSet(
            value = {"dataset/review/04-review.yml"},
            cleanBefore = true,
            cleanAfter = true
    )
    @WithMockUser(roles = "STUDENT")
    @SneakyThrows
    void getUserReviewsWithStatus(){

        mockMvc.perform(get("/api/user/reviews")
                        .param("status", "CREATED")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.size()", is(1)))
                .andExpect(jsonPath("$[0].status", is("CREATED")));
    }

    @Test
    @DisplayName("Получение ревью с ролью STUDENT, без передачи статуса, ожидается 200")
    @DataSet(
            value = {"dataset/review/04-review.yml"},
            cleanBefore = true,
            cleanAfter = true
    )
    @WithMockUser(roles = "STUDENT")
    @SneakyThrows
    void getUserReviewsWithoutStatus(){

        mockMvc.perform(get("/api/user/reviews")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.size()", is(3)))
                .andExpect(jsonPath("$[0].status", is("CREATED")))
                .andExpect(jsonPath("$[1].status", is("COMPLETED")))
                .andExpect(jsonPath("$[2].status", is("CANCELED")));
    }

    @Test
    @DisplayName("Пользователь не аутентифицирован, ожидается 401")
    @SneakyThrows
    void getUserReviewsNotAuthenticated(){
        mockMvc.perform(get("/api/user/reviews")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Недостаточно прав, пользователь с неправильной ролью, ожидается 403")
    @WithMockUser(roles = "USER")
    @SneakyThrows
    void getUserReviewsWithWrongRole(){
        mockMvc.perform(get("/api/user/reviews")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Неправильные параметры запроса, ожидается 400")
    @DataSet(
            value = {"dataset/review/04-review.yml"},
            cleanBefore = true,
            cleanAfter = true
    )
    @WithMockUser(roles = "STUDENT")
    @SneakyThrows
    void shouldReturnsBadRequest(){
        mockMvc.perform(get("/api/user/reviews")
                        .param("status", "INVALID_STATUS")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}
