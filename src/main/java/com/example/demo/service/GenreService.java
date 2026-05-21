package com.example.demo.service;

import com.example.demo.dto.GenreDTO;

import java.util.List;

public interface GenreService {

    GenreDTO create(GenreDTO dto);

    List<GenreDTO> getAll();
}