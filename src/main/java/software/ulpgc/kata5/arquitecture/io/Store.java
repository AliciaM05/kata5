package software.ulpgc.kata5.arquitecture.io;

import software.ulpgc.kata5.arquitecture.model.Movie;

import java.util.stream.Stream;

public interface Store {
    Stream<Movie> movies();

}
