package sait.mms.manager;

import sait.mms.problemdomain.Movie;

import java.io.*;
import java.util.*;

public class MovieManager {

    private ArrayList<Movie> movies;
    private Scanner scanner;

    public MovieManager() {
        movies = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    
    public void loadMovieList() {
        try (BufferedReader reader = new BufferedReader(new FileReader("res/movies.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                int duration = Integer.parseInt(parts[0].trim());
                String title = parts[1].trim();
                int year = Integer.parseInt(parts[2].trim());

                movies.add(new Movie(duration, title, year));
            }
        } catch (IOException e) {
            System.out.println("Error loading movie file.");
        }
    }

    
    public void displayMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\nMovie Management system");
            System.out.println("1\tAdd New Movie and Save");
            System.out.println("2\tGenerate List of Movies Released in a Year");
            System.out.println("3\tGenerate List of Random Movies");
            System.out.println("4\tExit\n");

            System.out.print("Enter an option: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addMovie();
                    break;
                case 2:
                    generateMovieListInYear();
                    break;
                case 3:
                    generateRandomMovieList();
                    break;
                case 4:
                    saveMovieListToFile();
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid option!");
            }
        }
    }

  
    public void addMovie() {
        System.out.print("\nEnter duration: ");
        int duration = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter movie title: ");
        String title = scanner.nextLine();

        System.out.print("Enter year: ");
        int year = scanner.nextInt();

        if (duration <= 0 || year <= 0 || title.isEmpty()) {
            System.out.println("Invalid input. Movie not added.");
            return;
        }

        movies.add(new Movie(duration, title, year));
        saveMovieListToFile();

        System.out.println("\nSaving movies...");
        System.out.println("Added movie to the data file.");
    }

   
    public void generateMovieListInYear() {
        System.out.print("\nEnter in year: ");
        int year = scanner.nextInt();

        int totalDuration = 0;

        System.out.println("\nMovie List");
        System.out.println("Duration\tYear\tTitle");

        for (Movie movie : movies) {
            if (movie.getYear() == year) {
                System.out.println(movie);
                totalDuration += movie.getDuration();
            }
        }

        System.out.println("\nTotal duration: " + totalDuration + " minutes");
    }

   
    public void generateRandomMovieList() {
        System.out.print("\nEnter number of movies: ");
        int count = scanner.nextInt();

        if (count <= 0 || count > movies.size()) {
            System.out.println("Invalid number.");
            return;
        }

        Collections.shuffle(movies);
        int totalDuration = 0;

        System.out.println("\nMovie List");
        System.out.println("Duration\tYear\tTitle");

        for (int i = 0; i < count; i++) {
            Movie movie = movies.get(i);
            System.out.println(movie);
            totalDuration += movie.getDuration();
        }

        System.out.println("\nTotal duration: " + totalDuration + " minutes");
    }

   
    public void saveMovieListToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("res/movies.txt"))) {
            for (Movie movie : movies) {
                writer.println(
                        movie.getDuration() + "," +
                        movie.getTitle() + "," +
                        movie.getYear()
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving movie file.");
        }
    }
}
