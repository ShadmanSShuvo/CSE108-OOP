public class MovieCollection {
    private Movie[] movies;
    private int count;
    private static final int MAX_MOVIES = 100;

    public MovieCollection() {
        movies = new Movie[MAX_MOVIES];
        count = 0;
    }

    public void addMovie(Movie movie) {
        if (count < MAX_MOVIES) {
            movies[count] = movie;
            count++;
        }
    }

    public Movie searchMovie(String title) {
        for (int i = 0; i < count; i++) {
            if (movies[i].getTitle().equalsIgnoreCase(title)) {
                return movies[i];
            }
        }
        return null;
    }

    public boolean rentMovie(String title) {
        Movie movie = searchMovie(title);
        if (movie != null) {
            return movie.rentMovie();
        }
        return false;
    }
}