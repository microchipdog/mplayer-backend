package com.microchipdog.mplayer.search.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.microchipdog.mplayer.catalog.model.Provider;
import com.microchipdog.mplayer.catalog.model.dto.TrackDto;
import com.microchipdog.mplayer.search.service.SearchService;

import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/v1/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping
    public List<TrackDto> search(
        @RequestParam @NotBlank String query,
        @RequestParam Provider provider
    ) {
        return searchService.search(query.strip(), provider);
    }
}
