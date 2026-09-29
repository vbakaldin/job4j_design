package ru.job4j.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.function.Predicate;

public class Search {
    public static void main(String[] args) throws IOException {
        validate(args);
        Path start = Paths.get(args[0]);
        search(start, path -> path.toFile().getName().endsWith(args[1])).forEach(System.out::println);
    }

    private static void validate(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException(
                    "Expected two arguments: starting directory and file extension."
            );
        }
        if (args[0].isBlank() || !Files.isDirectory(Paths.get(args[0]))) {
            throw new IllegalArgumentException("The first argument must be an existing directory.");
        }
        if (args[1].isBlank()) {
            throw new IllegalArgumentException("The file extension must not be blank.");
        }
    }

    public static List<Path> search(Path root, Predicate<Path> condition) throws IOException {
        SearchFiles searcher = new SearchFiles(condition);
        Files.walkFileTree(root, searcher);
        return searcher.getPaths();
    }
}