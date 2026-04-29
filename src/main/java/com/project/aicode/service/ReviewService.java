package com.project.aicode.service;

import com.project.aicode.dto.ReviewRequest;
import com.project.aicode.dto.ReviewResponse;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

// @Service
// public class ReviewService {

//     public ReviewResponse reviewCode(ReviewRequest request) {

//         String feedback = "Code looks good. Consider adding logging and exception handling.";

//         return ReviewResponse.builder()
//                 .feedback(feedback)
//                 .build();
//     }
// }

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final AiService aiService;

    public ReviewResponse reviewCode(ReviewRequest request) {

        String feedback = aiService.getCodeReview(
                request.getCode(),
                request.getLanguage()
        );

        return ReviewResponse.builder()
                .feedback(feedback)
                .build();
    }
}