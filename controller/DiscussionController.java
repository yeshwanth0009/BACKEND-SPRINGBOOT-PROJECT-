package com.samvidhan.connect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.samvidhan.connect.model.Discussion;
import com.samvidhan.connect.repository.DiscussionRepository;

@RestController
@RequestMapping("/api/discussions")
@CrossOrigin(origins = "*")
public class DiscussionController {

    @Autowired
    private DiscussionRepository discussionRepository;

    @GetMapping
    public List<Discussion> getAllDiscussions() {
        return discussionRepository.findAll();
    }

    @PostMapping
    public Discussion addDiscussion(@RequestBody Discussion discussion) {
        return discussionRepository.save(discussion);
    }
}