public class AfficheManager {
    private Movie[] movies;
    private int limit;

    public AfficheManager() {
        this.movies = new Movie[0];
        this.limit = 5;
    }

    public AfficheManager(int limit) {
        this.movies = new Movie[0];
        this.limit = limit;
    }

    public void add(Movie movie) {
        Movie[] newMovies = new Movie[movies.length + 1];
        for (int i = 0; i < movies.length; i++) {
            newMovies[i] = movies[i];
        }
        newMovies[movies.length] = movie;
        movies = newMovies;
    }

    public Movie[] findAll() {
        Movie[] result = new Movie[movies.length];
        for (int i = 0; i < movies.length; i++) {
            result[i] = movies[i];
        }
        return result;
    }

    public Movie[] findLast() {
        int resultLength;
        if (movies.length < limit) {
            resultLength = movies.length;
        } else {
            resultLength = limit;
        }

        Movie[] result = new Movie[resultLength];
        for (int i = 0; i < resultLength; i++) {
            result[i] = movies[movies.length - 1 - i];
        }
        return result;
    }

    public int getLimit() {
        return limit;
    }
}
