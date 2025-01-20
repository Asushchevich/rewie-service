package com.itm.space.reviewservice.controller;

import com.itm.space.reviewservice.dto.response.ReviewResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import static com.itm.space.reviewservice.constant.ApiConstant.REVIEW_URL;

@Tag(name = "ReviewController", description = "API для получения ревью пользователем")
@RequestMapping(REVIEW_URL)
@PreAuthorize("hasAnyRole('ROLE_STUDENT', 'ROLE_MENTOR')")
public interface ReviewController {

    @Operation(
            summary = "Получение ревью пользователя",
            description = "Получение всех ревью пользователя. Если не передан параметр статуса ревью, отображаются все ревью."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешное получение ревью"),
            @ApiResponse(responseCode = "400", description = "Неправильные параметры запроса"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "403", description = "Недостаточно прав пользователя"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @GetMapping
    ResponseEntity<List<ReviewResponse>> getUserReviews(
            @RequestParam(value = "status", required = false) String status);
}