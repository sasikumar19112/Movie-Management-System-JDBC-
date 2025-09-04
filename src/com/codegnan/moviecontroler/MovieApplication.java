package com.codegnan.moviecontroler;

import java.util.List;

import com.codegnan.movie.Movie;
import com.codegnan.movieException.MovieNotFoundException;
import com.codegnan.service.MovieService;
import com.codegnan.service.MovieServiceImpl;

public class MovieApplication {

	public static void main(String[] args) {
		MovieService s1=new MovieServiceImpl();
		 
//		s1.save(new Movie(1,"agadu","telugu","sukumar",150));
//		s1.save(new Movie(2,"singam","tamil","sasikumar",500));
//		s1.save(new Movie(3,"et","telugu","nanimanoj",450));
		  
		
//		List<Movie> movie=s1.findAll();
//		for(Movie m:movie) {
//			System.out.println(m);
//		}
		
		
		
		
//		try {
//			Movie mov=s1.findById(1);
//		System.out.println("found :"+mov);
//
//		} catch (MovieNotFoundException m) {
//		
//			m.printStackTrace();
//		}
		
		
//		try {
//			s1.update(new Movie(3,"jaibheem","hindi","kumar",160));
//		} catch (MovieNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		
		try {
			s1.delete(3);
		} catch (MovieNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
