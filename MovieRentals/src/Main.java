import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Movie> movieList = new ArrayList<>();
        movieList.add(new Movie("The Shawshank Redemption", "Drama", 1994, true));
        movieList.add(new Movie("Francis 2: Revenge of the Scones", "Scone-Fi", 2020, true));
        movieList.add(new Movie("The Godfather", "Crime/Drama", 1972, true));
        movieList.add(new Movie("Francis 3: The Fall of the Theres", "Crime/Drama", 2023, true));
        movieList.add(new Movie("Asconegers Assemble. A Francis Tale", "Action/Scone-fi", 2025, true));
        movieList.add(new Movie("(Documentary) The Studio 20 massacre. The UML harbor butcher", "Crime/Drama", 1990, true));
        movieList.add(new Movie("The Dark Knight", "Action/Crime", 2008, true));
        movieList.add(new Movie("Scone Fiction", "Crime/Drama", 1994, true));
        movieList.add(new Movie("Anthony: Seeing White", "Drama/Racism", 1994, true));
        movieList.add(new Movie("Inception", "Sci-Fi/Thriller", 2010, true));
        movieList.add(new Movie("Fight Club", "Action", 1999, true));
        movieList.add(new Movie("The Matrix", "Sci-Fi/Action", 1999, true));
        movieList.add(new Movie("GoodFellas", "Crime/Drama", 1990, true));
        movieList.add(new Movie("Evans begins: A UML Tale", "Horror/Drama", 2025, true));
        movieList.add(new Movie("GPTMan: SEE MEEE", "Action", 2025, true));
        movieList.add(new Movie("Back of the class Highs", "Comedy", 1990, true));
        movieList.add(new Movie("(Documentary) Bananas: A Mood lifting Experience", "Informative", 1990, true));
        movieList.add(new Movie("Oh God: Johnny is there", "Horror", 1990, true));
        movieList.add(new Movie("(Documentary)Become Sucessful and make 2 rands", "Informative", 1990, true));
        movieList.add(new Movie("(Documentary)The Mecer Files: the 60", "Crime/Drama", 1990, true));

        Scanner userInput = new Scanner(System.in);
        System.out.println("Are you a 1:customer or a 2:staff member");
        int choice = userInput.nextInt();
        if (choice == 1) {
            System.out.println("What is your name?");
            String name = userInput.next();
            System.out.println("What is your ID?");
            int ID = userInput.nextInt();
            Customer customer = new Customer(ID, name);
            while (true) {
                boolean exit = false;
                System.out.println("=============Menu===========");
                System.out.println("1:Display movies 2:Rent movie 3:Return movie 4:Rental Tracker 5:Exit");
                int option = userInput.nextInt();
                switch (option) {
                    case 1 -> {
                        int i = 1;

                        for (Movie movie : movieList) {
                            System.out.println(i + ": " + movie.toString());
                            i++;
                        }
                    }
                    case 2 -> {
                        System.out.println("What movie will you rent?");
                        int movieChoice = userInput.nextInt();
                        if (movieList.get(movieChoice - 1).isAvailibility()) {
                            customer.addRental(movieList.get(movieChoice - 1));
                            movieList.get(movieChoice - 1).setAvailibility(false);
                        } else {
                            System.out.println("Movie not available");
                        }

                    }
                    case 3 -> {
                        System.out.println("What movie will you remove?");
                        int movieChoice = userInput.nextInt();
                        movieList.get(movieChoice - 1).setAvailibility(true);
                        customer.returnRental(movieList.get(movieChoice - 1));

                    }
                    case 4 -> {
                        System.out.println(customer.getCustomerID() + " " + customer.getName());
                        if (!customer.getRentals().isEmpty()) {
                            for (Rental rental : customer.getRentals()) {
                                System.out.println(rental.toString());
                            }
                        } else {
                            System.out.println("No Movies Rented");
                        }
                    }

                    case 5 -> {
                        exit = true;
                    }
                }
                if (exit) {

                    break;
                }
            }


        } else if (choice == 2) {
            System.out.println("What is your name?");
            String name = userInput.next();
            System.out.println("What is your ID?");
            int ID = userInput.nextInt();
            System.out.println("What is your race?");
            String race = userInput.next();
            System.out.println("What is your role?");
            String role = userInput.next();

            Staff staff = new Staff(name, race, ID, role);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm");
            LocalTime time = LocalTime.now();

            System.out.println("You started work at " + time.format(formatter) + " Thank you corporate slave");

        }
    }
}