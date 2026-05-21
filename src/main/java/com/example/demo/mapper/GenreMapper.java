package com.example.demo.mapper;

import com.example.demo.dto.GenreDTO;
import com.example.demo.entity.Genre;
import org.springframework.stereotype.Component;

@Component
public class GenreMapper {

    public GenreDTO toDTO(Genre genre) {

        GenreDTO dto = new GenreDTO();

        dto.setId(genre.getId());
        dto.setName(genre.getName());

        return dto;
    }

    public Genre toEntity(GenreDTO dto) {

        Genre genre = new Genre();

        genre.setId(dto.getId());
        genre.setName(dto.getName());

        return genre;
    }
}