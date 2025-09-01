package com.devsuperior.movieflix.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.services.MovieService;

@RestController
@RequestMapping(value = "/movies")
public class MovieController {

	@Autowired
	private MovieService movieService;
	
    @PreAuthorize("hasAnyRole('VISITOR', 'MEMBER')")
	@GetMapping("/{id}")
	public ResponseEntity<MovieDetailsDTO> findById(@PathVariable Long id) {
    	MovieDetailsDTO dto = movieService.findById(id);
		return ResponseEntity.ok().body(dto);
	}

    @PreAuthorize("hasAnyRole('VISITOR', 'MEMBER')")
	@GetMapping
	public ResponseEntity<Page<MovieCardDTO>> findByGenre(
			@RequestParam(value = "genreId", required = false) Long genreId, 
			Pageable pageable) {
    	Page<MovieCardDTO> page = movieService.findByGenre(genreId, pageable);
		return ResponseEntity.ok().body(page);
	} 
    
    @PreAuthorize("hasAnyRole('VISITOR', 'MEMBER')")
	@GetMapping("/{id}/reviews")
	public ResponseEntity<List<ReviewDTO>> findByReview(@PathVariable Long id) {
    	List<ReviewDTO> list = movieService.findByReview(id);
		return ResponseEntity.ok().body(list);
	}
}
