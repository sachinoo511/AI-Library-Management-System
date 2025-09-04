package com.pineaster.lms.Recommendation.repo;

import com.pineaster.lms.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorReo extends JpaRepository<Author, Integer> {
}
