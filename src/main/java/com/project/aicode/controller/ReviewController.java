package com.project.aicode.controller;

import com.project.aicode.dto.ReviewRequest;
import com.project.aicode.dto.ReviewResponse;
import com.project.aicode.service.ReviewService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/review")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // @PostMapping
    // public ReviewResponse reviewCode(@RequestBody ReviewRequest request) {

    //     // Debug
    //     System.out.println("CODE: " + request.getCode());
    //     System.out.println("LANG: " + request.getLanguage());

    //     // Basic validation
    //     if (request.getCode() == null || request.getLanguage() == null) {
    //         throw new RuntimeException("Code or Language is missing in request");
    //     }

    //     return reviewService.reviewCode(request);
    // }

    @PostMapping
    public ReviewResponse reviewCode(@Valid @RequestBody ReviewRequest request) {
        return reviewService.reviewCode(request);
    }
}