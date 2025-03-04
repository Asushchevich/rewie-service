package com.itm.space.reviewservice.controller;

import com.github.database.rider.core.api.dataset.DataSet;
import com.itm.space.reviewservice.BaseIntegrationTest;
import com.itm.space.reviewservice.constant.ApiConstant;
import lombok.SneakyThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.stream.Stream;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class SlotControllerTest extends BaseIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    static Stream<Arguments> slotProvider() {
        return Stream.of(
                Arguments.of(0, "1111dd8c-875b-479f-a790-f35227960902", "2097558c-870b-479f-a790-f35227960902", "2024-06-12", "20:55:15", "21:55:15"),
                Arguments.of(1, "1221dd8c-875b-479f-a790-f35227960902", "2097558c-870b-479f-a790-f35227960902", "2024-06-12", "21:55:15", "22:55:15"),
                Arguments.of(2, "1331dd8c-875b-479f-a790-f35227960902", "2097558c-870b-479f-a790-f35227960902", "2024-06-12", "22:55:15", "23:55:15")
        );
    }

    @ParameterizedTest
    @MethodSource("slotProvider")
    @DisplayName("Получение всех установленных слотов ментором, если слот свободен - 200")
    @DataSet(value = "dataset/mentorSlot/MentorSlotList.yml", cleanBefore = true, cleanAfter = true)
    @WithMockUser(username = "2097558c-870b-479f-a790-f35227960902",roles = "MENTOR")
    @SneakyThrows
    void getMentorSlots_shouldReturnAllSlots(int index, String id, String mentorId, String date, String startTime, String endTime) {

        mockMvc.perform(get(ApiConstant.SLOTS_URL)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.size()", is(3)))
                .andExpect(jsonPath("$[" + index + "].id", is(id)))
                .andExpect(jsonPath("$[" + index + "].mentorId", is(mentorId)))
                .andExpect(jsonPath("$[" + index + "].date", is(date)))
                .andExpect(jsonPath("$[" + index + "].startTime", is(startTime)))
                .andExpect(jsonPath("$[" + index + "].endTime", is(endTime)));
    }

    @Test
    @DisplayName("Пользователь не аутентифицирован - 401")
    @SneakyThrows
    void getMentorSlotsUnauthorized() {
        mockMvc.perform(get(ApiConstant.SLOTS_URL)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Недостаточно прав доступа - 403")
    @WithMockUser(roles = "USER")
    @SneakyThrows
    void getMentorSlotsForbidden() {
        mockMvc.perform(get(ApiConstant.SLOTS_URL)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Слоты не найдены - 404")
    @DataSet(value = "dataset/mentorSlot/MentorWithoutSlot.yml", cleanBefore = true, cleanAfter = true)
    @WithMockUser(username = "2097558c-870b-479f-a790-f35227960902", roles = "MENTOR")
    @SneakyThrows
    void getMentorSlotsNotFound() {
        mockMvc.perform(get(ApiConstant.SLOTS_URL)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code", is(404)))
                .andExpect(jsonPath("$.type", is("Not Found")))
                .andExpect(jsonPath("$.message", is("Slot not found: Слотов для данного ментора не найдено")));
    }
}