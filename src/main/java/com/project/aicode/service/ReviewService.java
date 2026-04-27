package com.project.aicode.service;

import com.project.aicode.dto.ReviewRequest;
import com.project.aicode.dto.ReviewResponse;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    public ReviewResponse reviewCode(ReviewRequest request) {

        String feedback = "Code looks good. Consider adding logging and exception handling.";

        return ReviewResponse.builder()
                .feedback(feedback)
                .build();
    }
}