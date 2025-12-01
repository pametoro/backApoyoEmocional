package com.backend.appmovil1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.appmovil1.dto.EmotionDto;
import com.backend.appmovil1.model.Emotion;
import com.backend.appmovil1.service.EmotionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/emotions")
@CrossOrigin("*")
@Tag(name = "Emociones", description = "Endpoints para registrar y obtener emociones del usuario")
public class EmotionController {

    @Autowired
    private EmotionService emotionService;

    @Operation(
            summary = "Registrar emoción",
            description = "Guarda una emoción ingresada por el usuario",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Emoción creada",
                            content = @Content(schema = @Schema(implementation = Emotion.class))),
                    @ApiResponse(responseCode = "400", description = "Datos inválidos")
            }
    )
    @PostMapping
    public Emotion crearEmotion(@Valid @RequestBody EmotionDto dto) {
    return emotionService.crearEmotion(dto);
    }

    @Operation(
            summary = "Listar emociones",
            description = "Devuelve todas las emociones guardadas",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
            }
    )
    @GetMapping
    public List<Emotion> obtenerEmotions() {
        return emotionService.obtenerTodas();
    }
}
