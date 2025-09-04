package com.codegnan.movie;

public class Movie {
 private int id;
 private String title;
 private String language;
 private String directorName;
 private int ticketprice;
public Movie(int id, String title, String language, String directorName, int ticketprice) {
	super();
	this.id = id;
	this.title = title;
	this.language = language;
	this.directorName = directorName;
	this.ticketprice = ticketprice;
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getTitle() {
	return title;
}

public void setTitle(String title) {
	this.title = title;
}

public String getLanguage() {
	return language;
}
public void setLanguage(String language) {
	this.language = language;
}

public String getDirectorName() {
	return directorName;
}

public void setDirectorName(String directorName) {
	this.directorName = directorName;
}

public int getTicketprice() {
	return ticketprice;
}

public void setTicketprice(int ticketprice) {
	this.ticketprice = ticketprice;
}
@Override
public String toString() {
	return "Movie [id=" + id + ", title=" + title + ", language=" + language + ", directorName=" + directorName
			+ ", ticketprice=" + ticketprice + "]";
}
 
 

}
