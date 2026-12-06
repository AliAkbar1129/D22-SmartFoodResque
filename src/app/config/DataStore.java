package app.config;

import app.controller.FoodRescueService;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DataStore {
    private final Path file;

    public DataStore() {
        this(Paths.get("foodrescue.dat"));
    }

    public DataStore(Path file) {
        this.file = file;
    }

    public boolean exists() {
        return Files.exists(file);
    }

    public void save(FoodRescueService service) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file.toFile()))) {
            out.writeObject(service);
        }
    }

    public FoodRescueService load() throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file.toFile()))) {
            return (FoodRescueService) in.readObject();
        }
    }
}
