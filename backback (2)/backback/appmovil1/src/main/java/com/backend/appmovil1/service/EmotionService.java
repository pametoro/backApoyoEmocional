package com.backend.appmovil1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.appmovil1.dto.EmotionDto;
import com.backend.appmovil1.model.Emotion;
import com.backend.appmovil1.repository.EmotionRepository;

@Service
public class EmotionService {

    @Autowired
    private EmotionRepository emotionRepository;

    public Emotion crearEmotion(EmotionDto dto) {
        Emotion emotion = Emotion.builder()
                .nombreUsuario(dto.getNombreUsuario())
                .emocionTexto(dto.getEmocionTexto())
                .build();

        return emotionRepository.save(emotion);
    }

    public List<Emotion> obtenerTodas() {
        return emotionRepository.findAll();
    }
}
