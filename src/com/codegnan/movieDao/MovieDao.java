package com.codegnan.movieDao;

import java.util.List;

import com.codegnan.movie.Movie;

import com.codegnan.movieException.MovieNotFoundException;

public interface MovieDao {
	public void addMovie(Movie movie);
	public Movie getMovieById(int id)throws MovieNotFoundException;
	List<Movie>getAllMovies();
	public void updateMovie(Movie movie)throws MovieNotFoundException;
	public void deleteMovie(int id) throws MovieNotFoundException;

}
