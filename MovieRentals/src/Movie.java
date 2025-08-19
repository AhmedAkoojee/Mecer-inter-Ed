public class Movie {
    private String title;
    private String genre;
    private int year;
    private boolean availibility;

    public Movie(String title, String genre, int year, boolean availibility) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.availibility = availibility;
    }

    public void setAvailibility(boolean a) {
        this.availibility = a;

    }

    public boolean isAvailibility() {
        return availibility;
    }

    public String toString() {
        return title + " : " + genre + " | Made In: " + year + " | In stock: " + availibility;
    }

    public String rentalString() {
        return title + " : " + genre + " | Made In: " + year;
    }
}
