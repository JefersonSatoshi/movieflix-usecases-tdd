package com.devsuperior.movieflix.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.projections.ReviewProjection;
import com.devsuperior.movieflix.repositories.ReviewRepository;

@Service
public class ReviewService {
	
	@Autowired
	private ReviewRepository reviewRepository;
	
	@Autowired
	private AuthService authService;

	@Transactional
	public ReviewDTO insert(ReviewDTO dto) {
		
		Review entity = new Review();
		entity.setText(dto.getText());
		
		Movie movie = new Movie();
		movie.setId(dto.getMovieId());
		entity.setMovie(movie);
		
		User user = authService.authenticated();
		entity.setUser(user);
		entity = reviewRepository.save(entity);
		
		
		return new ReviewDTO(entity);
	}

	@Transactional(readOnly = true)
	public List<ReviewDTO> findByReview(Long id) {
		
		List<ReviewProjection> list = reviewRepository.findByReview(id);
		
		return list.stream()
	               .map(x -> new ReviewDTO(
	                       x.getReviewId(),
	                       x.getReviewText(),
	                       x.getMovieId(),
	                       x.getUserId(),
	                       x.getUserName(),
	                       x.getUserEmail()))
	               .toList();
	}
}
