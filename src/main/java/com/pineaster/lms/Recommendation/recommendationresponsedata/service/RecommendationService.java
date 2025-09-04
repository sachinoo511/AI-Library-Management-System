package com.pineaster.lms.Recommendation.recommendationresponsedata.service;

import com.pineaster.lms.Recommendation.integration.client.RecommendationClient;
import com.pineaster.lms.Recommendation.recommendationRequestData.RecommendationResponse;
import com.pineaster.lms.Recommendation.recommendationService.model.RecommendationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {

    @Autowired
    private RecommendationClient recommendationClient;

    public RecommendationResponse getBookRecommendations(Integer userId, int numRecommendations) {
        RecommendationRequest request = new RecommendationRequest();
        request.setUserId(userId);
        request.setNumRecommendations(numRecommendations);

        return recommendationClient.getRecommendations(request);
    }
}
