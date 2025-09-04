package com.codegnan.movieDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.movie.DBConnection;
import com.codegnan.movie.Movie;
import com.codegnan.movieException.MovieNotFoundException;

public class MovieDaoimpl implements MovieDao {

	@Override
	public void addMovie(Movie movie) {
		String sqlQuery="insert into movie (id,title,language,directorName,ticketprice) values(?,?,?,?,?)";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pst=con.prepareStatement(sqlQuery)){
			pst.setInt(1, movie.getId());
			pst.setString(2, movie.getTitle());
			pst.setString(3, movie.getLanguage());
			pst.setString(4, movie.getDirectorName());
			pst.setInt(5, movie.getTicketprice());
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==1) {
				System.out.println("inserted suffelly:"+rowsAffected);
			}else {
				System.out.println("insertion failure");
			}
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public Movie getMovieById(int id) throws MovieNotFoundException {
		String sqlQuery="select * from movie where id=?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pst=con.prepareStatement(sqlQuery)){
			pst.setInt(1,id);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				return new Movie(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getInt(5));
			}else {
				throw new MovieNotFoundException("movie with id :"+id+"not found movie");
				
			}
			
		}catch(SQLException e) {
			//e.printStackTrace();
			throw new MovieNotFoundException("error fetching movie with id:"+id+":"+e.getMessage());
			
		}
		
		
	}

	@Override
	public List<Movie> getAllMovies() {
		List<Movie>list=new ArrayList<>();
		String sqlQuery="select * from movie";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pst=con.prepareStatement(sqlQuery)){
			ResultSet rs=pst.executeQuery();
			System.out.println("id\ttitle\tlanguage\tdirectorName\tticketprice");
			System.out.println("====================");
			while(rs.next()) {
				list.add(new Movie(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getInt(5)));
			}
			
		}catch(SQLException e) {
			System.out.println("error fetching all employees:"+e.getMessage());
			
		}
		return list;
	}

	@Override
	public void updateMovie(Movie movie) throws MovieNotFoundException {
		String sqlQuery="update movie set title=?,language=?,directorName=?,ticketprice=? where id=?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pst=con.prepareStatement(sqlQuery)){
			pst.setString(1, movie.getTitle());
			pst.setString(2, movie.getLanguage());
			pst.setString(3, movie.getDirectorName());
			pst.setInt(4, movie.getTicketprice());
			pst.setInt(5, movie.getId());
			int rowsAffected =pst.executeUpdate();
			if (rowsAffected==1) {
				System.out.println("moive is updated successfully");
			}else {
				throw new MovieNotFoundException("cannot update id"+movie.getId()+"notfound");
				
			}
			
			
			
		}catch(SQLException e) {
			System.out.println("error updating employee:"+e.getMessage());
			
		}
				
		
	}

	@Override
	public void deleteMovie(int id) throws MovieNotFoundException {
	        String sqlQuery="delete from movie where id=?";
	        try(Connection con=DBConnection.getConnection();
					PreparedStatement pst=con.prepareStatement(sqlQuery)){
	        	pst.setInt(1,id);
	        	int rowsAffected=pst.executeUpdate();
	        	if(rowsAffected==1) {
	        		System.out.println("movie id is deleted successfully");
	        	}else {
	        		throw new MovieNotFoundException("cannot delete id"+id+"not found");
	        	}
	        	
	        }catch(SQLException e) {
	        	System.out.println("error deleting movie"+e.getMessage());
	        }
		
	}

}
