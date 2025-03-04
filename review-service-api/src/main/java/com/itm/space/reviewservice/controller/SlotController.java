package com.itm.space.reviewservice.controller;

import com.itm.space.reviewservice.constant.ApiConstant;
import com.itm.space.reviewservice.dto.response.SlotResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;

@Tag(name = "SlotController", description = "API для получения ревью пользователем")
@PreAuthorize("hasRole('MENTOR')")
@RequestMapping(ApiConstant.SLOTS_URL)

public interface SlotController {
    @Operation(
            summary = "Получение слотов менторов",
            description = "Получение всех слотов менторов."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешное получение слоты"),
            @ApiResponse(responseCode = "400", description = "Неправильные параметры запроса"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "403", description = "Недостаточно прав пользователя"),
            @ApiResponse(responseCode = "404", description = "Слоты отсутствуют"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })

    @GetMapping
    ResponseEntity<List<SlotResponse>> getSlotsFromMentor(Principal principal);
}