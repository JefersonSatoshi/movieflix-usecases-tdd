package com.devsuperior.movieflix.repositories;


import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devsuperior.movieflix.entities.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
	
	@Query("SELECT m FROM Movie m JOIN FETCH m.genre WHERE m.id = :id")
	Optional<Movie> findByIdWithGenre(@Param("id") Long id);

	@Query(value = "SELECT m FROM Movie m JOIN FETCH m.genre g " 
			+ "WHERE (:genId IS NULL OR g.id = :genId) "
			+ "ORDER BY m.title ASC", countQuery = "SELECT COUNT(m) FROM Movie m "
			+ "WHERE (:genId IS NULL OR m.genre.id = :genId)")
	Page<Movie> searchMovies(@Param("genId") Long genId, Pageable pageable);
}
