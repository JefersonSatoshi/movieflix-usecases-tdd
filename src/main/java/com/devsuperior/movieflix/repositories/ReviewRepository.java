package com.devsuperior.movieflix.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.projections.ReviewProjection;

public interface ReviewRepository extends JpaRepository<Review, Long> {

	@Query("SELECT r.id AS reviewId, r.text AS reviewText, r.movie.id AS movieId, " +
		       "u.id AS userId, u.name AS userName, u.email AS userEmail " +
		       "FROM Review r JOIN r.user u " +
		       "WHERE r.movie.id = :id")
	List<ReviewProjection> findByReview(@Param("id") Long id);
}
