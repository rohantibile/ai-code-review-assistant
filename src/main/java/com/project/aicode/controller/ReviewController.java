package com.project.aicode.controller;

import com.project.aicode.dto.ReviewRequest;
import com.project.aicode.dto.ReviewResponse;
import com.project.aicode.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/review")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ReviewResponse reviewCode(@RequestBody ReviewRequest request) {
        return reviewService.reviewCode(request);
    }
}