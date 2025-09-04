package com.codegnan.service;

import java.util.List;

import com.codegnan.movie.Movie;
import com.codegnan.movieDao.MovieDao;
import com.codegnan.movieDao.MovieDaoimpl;
import com.codegnan.movieException.MovieNotFoundException;

public class MovieServiceImpl implements MovieService{
	MovieDao m1=new MovieDaoimpl();

	 //save method like insert records
	@Override
	public void save(Movie movie) {
		m1.addMovie(movie);
		
		
	}
     //findAll method
	@Override
	public List<Movie> findAll() {
		
		return m1.getAllMovies();
	}

	@Override
	public Movie findById(int id) throws MovieNotFoundException {
		
		return m1.getMovieById(id);
	}

	@Override
	public void update(Movie movie) throws MovieNotFoundException {
		m1.updateMovie(movie);
		
	}

	@Override
	public void delete(int id) throws MovieNotFoundException {
		m1.deleteMovie(id);
		
	}

}
