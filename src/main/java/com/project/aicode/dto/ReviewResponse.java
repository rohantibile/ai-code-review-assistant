package com.project.aicode.dto;

// import lombok.Builder;
// import lombok.Data;

// @Data
// public @Builder
// public class ReviewResponse {
//     private String feedback;
// }

// public class ReviewResponse {

//     private String feedback;

//     public ReviewResponse(String feedback) {
//         this.feedback = feedback;
//     }

//     public String getFeedback() {
//         return feedback;
//     }
// }

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReviewResponse {
    private String feedback;
}