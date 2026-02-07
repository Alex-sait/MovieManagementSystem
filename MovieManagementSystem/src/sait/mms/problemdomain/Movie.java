package sait.mms.problemdomain;


public class Movie {

    private int duration;
    private String title;
    private int year;

    public Movie(int duration, String title, int year) {
        this.duration = duration;
        this.title = title;
        this.year = year;
    }

    public int getDuration() {
        return duration;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

  
    public String toString() {
        return duration + "\t\t" + year + "\t" + title;
    }
}
