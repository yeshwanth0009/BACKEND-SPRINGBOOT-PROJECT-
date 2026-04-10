package com.samvidhan.connect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.samvidhan.connect.model.LegalInsight;
import com.samvidhan.connect.repository.LegalInsightRepository;

@RestController
@RequestMapping("/api/legal-insights")
@CrossOrigin(origins = "*")
public class LegalInsightController {

    @Autowired
    private LegalInsightRepository legalInsightRepository;

    @GetMapping
    public List<LegalInsight> getAllLegalInsights() {
        return legalInsightRepository.findAll();
    }

    @PostMapping
    public LegalInsight addLegalInsight(@RequestBody LegalInsight legalInsight) {
        return legalInsightRepository.save(legalInsight);
    }
}