package com.samvidhan.connect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.samvidhan.connect.model.Content;
import com.samvidhan.connect.repository.ContentRepository;

@RestController
@RequestMapping("/api/content")
@CrossOrigin(origins = "*")
public class ContentController {

    @Autowired
    private ContentRepository contentRepository;

    @GetMapping
    public List<Content> getAllContent() {
        return contentRepository.findAll();
    }

    @PostMapping
    public Content addContent(@RequestBody Content content) {
        return contentRepository.save(content);
    }
}