package com.codegnan.service;

import java.util.List;

import com.codegnan.movie.Movie;
import com.codegnan.movieException.MovieNotFoundException;

public interface MovieService {
 public void save(Movie movie);
 public List<Movie>findAll();
 public Movie findById(int id)throws MovieNotFoundException;
 public void update(Movie movie) throws MovieNotFoundException;
 public void delete(int id)throws MovieNotFoundException;
 
}
