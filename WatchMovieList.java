import java.util.ArrayList;
import java.util.Scanner;

public class WatchMovieList {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<String> movies = new ArrayList<>();

        int choice = 0;

        while (choice != 4) {

            System.out.println("\nMy Movie Watchlist");
            System.out.println("1. Add a movie");
            System.out.println("2. Remove a movie");
            System.out.println("3. View movies");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Enter a movie name: ");
                String movie = input.nextLine();

                movies.add(movie);
                System.out.println(movie + " was added!");

            } else if (choice == 2) {
                System.out.print("Enter a movie to remove: ");
                String movie = input.nextLine();

                movies.remove(movie);
                System.out.println(movie + " was removed!");

            } else if (choice == 3) {
                System.out.println("My Movie Watchlist:");
                System.out.println(movies);
                System.out.println("Total movies: " + movies.size());

            } else if (choice == 4) {
                System.out.println("Thank you for using the Movie Watchlist!");

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        input.close();
    }
}