package com.devsuperior.movieflix.projections;

public interface ReviewProjection {
	
    Long getReviewId();
    String getReviewText();
    Long getMovieId();
    Long getUserId();
    String getUserName();
    String getUserEmail();
}

