package com.pineaster.lms.Recommendation.repo;

import com.pineaster.lms.entity.BrowsingHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BrowsingRepo extends JpaRepository<BrowsingHistory, Integer> {

    List<BrowsingHistory> findByUser_UserId(Integer userId);
}