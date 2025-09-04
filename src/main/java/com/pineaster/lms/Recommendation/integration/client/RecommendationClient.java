package com.pineaster.lms.Recommendation.integration.client;

import com.pineaster.lms.Recommendation.recommendationRequestData.RecommendationResponse;
import com.pineaster.lms.Recommendation.recommendationService.model.RecommendationRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

@Component
public class RecommendationClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String RECOMMENDATION_API_URL = "http://127.0.0.1:5000/recommend";

    public RecommendationResponse getRecommendations(RecommendationRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        HttpEntity<RecommendationRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<RecommendationResponse> response = restTemplate.exchange(
                RECOMMENDATION_API_URL,
                HttpMethod.POST,
                entity,
                RecommendationResponse.class
        );

        return response.getBody();
    }
}
