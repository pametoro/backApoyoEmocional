package com.backend.appmovil1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.appmovil1.dto.UserDto;
import com.backend.appmovil1.model.User;
import com.backend.appmovil1.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User crearUsuario(UserDto dto) {
         User user = new User();
        user.setNombre(dto.getNombre());
        user.setCorreo(dto.getCorreo());
        user.setClave(dto.getClave());
        user.setDireccion(dto.getDireccion());
        user.setAceptaTerminos(dto.getAceptaTerminos());

        User saved = userRepository.save(user);

        dto.setId(saved.getId());
        return user;
    }

    public List<User> obtenerTodos() {
        return userRepository.findAll();
    }
}
