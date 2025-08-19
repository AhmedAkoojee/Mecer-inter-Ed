import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int customerID;
    private String name;
    private List<Rental> rentals;

    public Customer(int customerID, String name) {
        this.customerID = customerID;
        this.name = name;
        this.rentals = new ArrayList<>();
    }

    public void addRental(Movie movie) {
        LocalDate week = LocalDate.now().plusWeeks(1);
        rentals.add(new Rental(movie, week));

    }

    public void returnRental(Movie movie) {
        for (int i = 0; i < rentals.size(); i++) {
            if (rentals.get(i).getMovie().equals(movie)) {

                rentals.remove(i);
            }

        }

    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public String getName() {
        return name;
    }

    public int getCustomerID() {
        return customerID;
    }
}
