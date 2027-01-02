package com.mylearningdesk.springai.t07_outputconverters.model;

public class MovieRecommendation {

    private String movieName;
    private String releaseYear;
    private String genre;
    private String duration;
    private String description;

    public MovieRecommendation() {
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(String releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "MovieRecommendation{" +
                "movieName='" + movieName + '\'' +
                ", releaseYear='" + releaseYear + '\'' +
                ", genre='" + genre + '\'' +
                ", duration='" + duration + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
    //MovieRecommendation{
    //    movieName='Inception',
    //    releaseYear='2010',
    //    genre='Science Fiction',
    //    duration='148 minutes',
    //    description='A thief enters people's dreams to steal information.'
    //}
}