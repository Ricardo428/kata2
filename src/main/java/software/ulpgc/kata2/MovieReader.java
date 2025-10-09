package software.ulpgc.kata2;

import java.io.IOException;
import java.util.List;

public interface MovieReader {
    List<Movie> readAllMovies() throws IOException;
}
