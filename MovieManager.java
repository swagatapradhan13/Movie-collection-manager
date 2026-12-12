import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class MovieManager {

    // Reads a whole number safely; keeps asking until the user types a valid one
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Shows the genre list and returns the chosen Genre.
    // If allowSkip is true, entering 0 returns null (meaning "keep current").
    private static Genre readGenre(Scanner sc, boolean allowSkip) {
        Genre[] genres = Genre.values();
        while (true) {
            System.out.println("Choose a genre:");
            for (int i = 0; i < genres.length; i++) {
                System.out.println((i + 1) + ") " + genres[i].getDisplayName());
            }
            if (allowSkip) {
                System.out.println("0) Keep current genre");
            }
            int choice = readInt(sc, "Enter genre number:");
            if (allowSkip && choice == 0) {
                return null;
            }
            if (choice >= 1 && choice <= genres.length) {
                return genres[choice - 1];
            }
            System.out.println("Invalid genre number. Try again.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("****THIS IS A MOVIE COLLECTION MANAGER***");

        MovieCollection movieCollection = new MovieCollection();

        // Initial movies
        movieCollection.addMovie(new Movie("Black Panther", 2022, Genre.ACTION, "Ryan Coogler"));
        movieCollection.addMovie(new Movie("Avatar", 2009, Genre.FANTASY, "James Cameron"));
        movieCollection.addMovie(new Movie("Jurassic World", 2022, Genre.SCI_FI, "Colin Trevorrow"));
        movieCollection.addMovie(new Movie("Dune", 2021, Genre.ACTION, "Denis Villeneuve"));
        movieCollection.addMovie(new Movie("Spider Man", 2021, Genre.FANTASY, "Jon Watts"));

        movieCollection.addMovie(new Movie("Little Women", 2019, Genre.DRAMA, "Greta Gerwig"));
        movieCollection.addMovie(new Movie("The Notebook", 2004, Genre.ROMANCE, "Nick Cassavetes"));
        movieCollection.addMovie(new Movie("La La Land", 2016, Genre.ROMANCE, "Damien Chazelle"));
        movieCollection.addMovie(new Movie("Atonement", 2007, Genre.DRAMA, "Joe Wright"));
        movieCollection.addMovie(new Movie("Pride and Prejudice", 2005, Genre.ROMANCE, "Joe Wright"));
        movieCollection.addMovie(new Movie("Sense and Sensibility", 1995, Genre.ROMANCE, "Ang Lee"));
        movieCollection.addMovie(new Movie("Emma", 2020, Genre.COMEDY, "Autumn de Wilde"));
        movieCollection.addMovie(new Movie("Zootopia", 2016, Genre.ANIMATION, "Byron Howard, Rich Moore"));
        movieCollection.addMovie(new Movie("Madagascar", 2005, Genre.ANIMATION, "Eric Darnell, Tom McGrath"));
        movieCollection.addMovie(new Movie("The Lion King", 1994, Genre.ANIMATION, "Roger Allers, Rob Minkoff"));
        movieCollection.addMovie(new Movie("10 Things I Hate About You", 1999, Genre.COMEDY, "Gil Junger"));
        movieCollection.addMovie(new Movie("How to Lose a Guy in 10 Days", 2003, Genre.COMEDY, "Donald Petrie"));
        movieCollection.addMovie(new Movie("13 Going on 30", 2004, Genre.COMEDY, "Gary Winick"));
        movieCollection.addMovie(new Movie("Pretty Woman", 1990, Genre.ROMANCE, "Garry Marshall"));
        movieCollection.addMovie(new Movie("When Harry Met Sally", 1989, Genre.ROMANCE, "Rob Reiner"));
        movieCollection.addMovie(new Movie("Exhuma", 2024, Genre.HORROR, "Jang Jae-hyun"));
        movieCollection.addMovie(new Movie("The Thing", 1982, Genre.HORROR, "John Carpenter"));
        movieCollection.addMovie(new Movie("The Devil Wears Prada", 2006, Genre.COMEDY, "David Frankel"));
        movieCollection.addMovie(new Movie("Cinderella", 1950, Genre.ANIMATION, "Clyde Geronimi, Wilfred Jackson, Hamilton Luske"));
        movieCollection.addMovie(new Movie("The Little Mermaid", 1989, Genre.ANIMATION, "Ron Clements, John Musker"));
        movieCollection.addMovie(new Movie("Beauty and the Beast", 1991, Genre.ANIMATION, "Gary Trousdale, Kirk Wise"));
        movieCollection.addMovie(new Movie("Mulan", 1998, Genre.ANIMATION, "Tony Bancroft, Barry Cook"));

        int option;
        do {
            System.out.println("\nCHOOSE ANY OPTION FROM BELOW");
            System.out.println(
                    "1) Add a Movie\n" +
                    "2) Remove a Movie\n" +
                    "3) Display All Movies\n" +
                    "4) Display Movies by Genre\n" +
                    "5) Display Movies by Director\n" +
                    "6) Search Movie by Title\n" +
                    "7) Display Movies Sorted by Year\n" +
                    "8) Edit a Movie\n" +
                    "9) Exit"
            );
            option = readInt(sc, "Enter your choice:");

            switch (option) {
                case 1:
                    System.out.println("Enter Movie Title:");
                    String movieTitle = sc.nextLine();
                    int releaseYear = readInt(sc, "Enter Release Year:");
                    Genre movieGenre = readGenre(sc, false);
                    System.out.println("Enter Director:");
                    String director = sc.nextLine();
                    movieCollection.addMovie(new Movie(movieTitle, releaseYear, movieGenre, director));
                    System.out.println("Movie added successfully.");
                    break;

                case 2:
                    System.out.println("Enter the Title of the Movie to Remove:");
                    String titleToRemove = sc.nextLine();
                    if (movieCollection.removeMovie(titleToRemove)) {
                        System.out.println("Movie removed.");
                    } else {
                        System.out.println("No movie found with that title.");
                    }
                    break;

                case 3:
                    movieCollection.displayAllMovies();
                    break;

                case 4:
                    Genre genreToShow = readGenre(sc, false);
                    movieCollection.displayMoviesByGenre(genreToShow);
                    break;

                case 5:
                    System.out.println("Enter the director of your choice:");
                    movieCollection.displayMoviesByDirector(sc.nextLine());
                    break;

                case 6:
                    System.out.println("Enter the title (or part of it) to search:");
                    movieCollection.searchByTitle(sc.nextLine());
                    break;

                case 7:
                    movieCollection.displayMoviesSortedByYear();
                    break;

                case 8:
                    System.out.println("Enter the Title of the Movie to Edit:");
                    Movie movieToEdit = movieCollection.findMovie(sc.nextLine());
                    if (movieToEdit == null) {
                        System.out.println("No movie found with that title.");
                        break;
                    }
                    System.out.println("Current details:");
                    movieToEdit.displayInfo();
                    System.out.println("(Press Enter to keep the current value)");

                    System.out.println("New Title:");
                    String newTitle = sc.nextLine();
                    if (!newTitle.trim().isEmpty()) {
                        movieToEdit.setMovieTitle(newTitle);
                    }

                    System.out.println("New Release Year:");
                    String yearInput = sc.nextLine().trim();
                    if (!yearInput.isEmpty()) {
                        try {
                            movieToEdit.setReleaseYear(Integer.parseInt(yearInput));
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid year. Keeping the old year.");
                        }
                    }

                    Genre newGenre = readGenre(sc, true);
                    if (newGenre != null) {
                        movieToEdit.setGenre(newGenre);
                    }

                    System.out.println("New Director:");
                    String newDirector = sc.nextLine();
                    if (!newDirector.trim().isEmpty()) {
                        movieToEdit.setDirector(newDirector);
                    }
                    System.out.println("Movie updated.");
                    break;

                case 9:
                    System.out.println("The program exits!");
                    break;

                default:
                    System.out.println("Invalid option! Please choose again.");
            }
        } while (option != 9);

        sc.close();
    }
}

// A fixed set of allowed genres. Typos are impossible because the user picks from this list.
enum Genre {
    ACTION("Action"),
    FANTASY("Fantasy"),
    SCI_FI("Sci-fi"),
    COMEDY("Comedy"),
    DRAMA("Drama"),
    HORROR("Horror"),
    THRILLER("Thriller"),
    ROMANCE("Romance"),
    ANIMATION("Animation");

    private final String displayName;

    Genre(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

// Represents a single movie
class Movie {

    private String movieTitle;
    private int releaseYear;
    private Genre genre;
    private String director;

    public Movie(String movieTitle, int releaseYear, Genre genre, String director) {
        this.movieTitle = movieTitle;
        this.releaseYear = releaseYear;
        this.genre = genre;
        this.director = director;
    }

    // Getters
    public String getMovieTitle() {
        return movieTitle;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public Genre getGenre() {
        return genre;
    }

    public String getDirector() {
        return director;
    }

    // Setters
    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void displayInfo() {
        System.out.println("Title: " + movieTitle);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Genre: " + genre.getDisplayName());
        System.out.println("Director: " + director);
    }
}

// Manages the collection of movies
class MovieCollection {

    private ArrayList<Movie> movies;

    public MovieCollection() {
        movies = new ArrayList<>();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public boolean removeMovie(String title) {
        return movies.removeIf(movie -> movie.getMovieTitle().equalsIgnoreCase(title));
    }

    public Movie findMovie(String title) {
        for (Movie movie : movies) {
            if (movie.getMovieTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }
        return null;
    }

    public void displayAllMovies() {
        if (movies.isEmpty()) {
            System.out.println("No movies in the collection.");
            return;
        }
        for (Movie movie : movies) {
            movie.displayInfo();
            System.out.println();
        }
    }

    // Enums are compared with ==, since each constant exists only once
    public void displayMoviesByGenre(Genre genre) {
        boolean found = false;
        for (Movie movie : movies) {
            if (movie.getGenre() == genre) {
                movie.displayInfo();
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No movies found in that genre.");
        }
    }

    public void displayMoviesByDirector(String director) {
        boolean found = false;
        for (Movie movie : movies) {
            if (movie.getDirector().equalsIgnoreCase(director)) {
                movie.displayInfo();
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No movies found for that director.");
        }
    }

    public void searchByTitle(String keyword) {
        boolean found = false;
        for (Movie movie : movies) {
            if (movie.getMovieTitle().toLowerCase().contains(keyword.toLowerCase())) {
                movie.displayInfo();
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No movies match that title.");
        }
    }

    public void displayMoviesSortedByYear() {
        ArrayList<Movie> sortedMovies = new ArrayList<>(movies);
        sortedMovies.sort(Comparator.comparingInt(Movie::getReleaseYear));
        for (Movie movie : sortedMovies) {
            movie.displayInfo();
            System.out.println();
        }
    }
}