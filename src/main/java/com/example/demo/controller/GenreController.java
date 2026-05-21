package com.example.demo.controller;

import com.example.demo.dto.GenreDTO;
import com.example.demo.service.GenreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping("/create")
    public String createPage(Model model) {

        model.addAttribute("genre", new GenreDTO());

        return "genre-create";
    }

    @PostMapping("/create")
    public String createGenre(@ModelAttribute("genre") GenreDTO dto) {

        genreService.create(dto);

        return "redirect:/genres/list";
    }

    @GetMapping("/list")
    public String list(Model model) {

        model.addAttribute("genres", genreService.getAll());

        return "genre-list";
    }
}