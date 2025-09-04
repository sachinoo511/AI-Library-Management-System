package com.pineaster.lms.Recommendation.repo;


import com.pineaster.lms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  UserReo extends JpaRepository<User,Integer> {
}
