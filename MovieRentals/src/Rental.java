import java.time.LocalDate;

public class Rental {
    private Movie movie;
    private LocalDate returnDate;

    public Rental(Movie movie, LocalDate returnDate) {
        this.movie = movie;
        this.returnDate = returnDate;

    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDate getDate() {

        return returnDate;
    }

    public String toString() {
        return movie.rentalString() + "\nDue: " + returnDate;
    }

}
