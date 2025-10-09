package software.ulpgc.kata2;

import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class RemoteMovieReader implements MovieReader , Closeable {
    private final BufferedReader reader;

    public RemoteMovieReader() throws IOException {
        this.reader = createReader(createConnection());
        this.reader.readLine();
    }

    private BufferedReader createReader(URLConnection connection) throws IOException {
        return new BufferedReader(new InputStreamReader(new GZIPInputStream(new BufferedInputStream(connection.getInputStream()))));
    }

    private URLConnection createConnection() throws IOException {
        URL url = new URL("https://datasets.imdbws.com/title.basics.tsv.gz");
        URLConnection connection = url.openConnection();
        return connection;
    }


    @Override
    public List<Movie> readAllMovies() throws IOException {
        List<Movie> movies = new ArrayList<>();
        while (true) {
            Movie movie = readMovie();
            if (movie == null) break;
            movies.add(movie);
        }
        return movies;
    }

    private Movie readMovie() throws IOException {
        String line = this.reader.readLine();
        return line == null ? null: createMovie(line);
    }

    private Movie createMovie(String line) {
        return new  Movie(line.split("\t")[2],toInteger(line.split("\t")[7]));
    }

    private int toInteger(String s) {
        if (s.equals("\\N")) return 0;
        return Integer.parseInt(s);
    }

    @Override
    public void close() throws IOException {
        this.reader.close();
    }
}
