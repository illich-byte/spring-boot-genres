package com.example.demo.service;

import com.example.demo.dto.GenreDTO;
import com.example.demo.entity.Genre;
import com.example.demo.mapper.GenreMapper;
import com.example.demo.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public GenreServiceImpl(GenreRepository genreRepository,
                            GenreMapper genreMapper) {

        this.genreRepository = genreRepository;
        this.genreMapper = genreMapper;
    }

    @Override
public GenreDTO create(GenreDTO dto) {
    Genre genre = genreMapper.toEntity(dto);
    
    if (genre == null) {
        throw new IllegalArgumentException("Genre entity cannot be null");
    }

    genre = genreRepository.save(genre);
    return genreMapper.toDTO(genre);
}

    @Override
    public List<GenreDTO> getAll() {

        return genreRepository.findAll()
                .stream()
                .map(genreMapper::toDTO)
                .collect(Collectors.toList());
    }
}