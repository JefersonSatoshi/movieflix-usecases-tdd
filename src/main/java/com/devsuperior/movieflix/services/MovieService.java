package com.devsuperior.movieflix.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;

@Service
public class MovieService {
	
	@Autowired
	private MovieRepository movieRepository;
	
	@Autowired
	private ReviewService reviewService;

	@Transactional(readOnly = true)
	public MovieDetailsDTO findById(Long id) {
		
		Movie movie = movieRepository.findByIdWithGenre(id)
				.orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
		
		return new MovieDetailsDTO(movie, movie.getGenre());
	}
	
	@Transactional(readOnly = true)
	public Page<MovieCardDTO> findByGenre(Long genreId, Pageable pageable) {

		Long genId = (genreId != null && genreId != 0) ? genreId : null;

	    Page<Movie> page = movieRepository.searchMovies(genId, pageable);
	    return page.map(MovieCardDTO::new);
	}

	@Transactional(readOnly = true)
	public List<ReviewDTO> findByReview(Long id) {
		
		if (!movieRepository.existsById(id)) {
			throw new ResourceNotFoundException("ID not found: " + id);
		}
		
		List<ReviewDTO> list = reviewService.findByReview(id);
		return list;
	}
}
