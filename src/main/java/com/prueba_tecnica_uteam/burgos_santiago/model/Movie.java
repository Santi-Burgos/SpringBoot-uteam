package com.prueba_tecnica_uteam.burgos_santiago.model;

public class Movie {
  String movieTitle;
  String movieCategory;

  public Movie(){ }

  public Movie(String title, String category){
    this.setMovieTitle(title);
    this.setMovieCategory(category);
  }

  public void setMovieTitle(String title){
    this.movieTitle = title;
  }

  public String getMovieTitle(){
    return movieTitle;
  }

  public void setMovieCategory(String category){
    this.movieCategory = category;
  }

  public String getMovieCategory(){
    return movieCategory;
  }

}
