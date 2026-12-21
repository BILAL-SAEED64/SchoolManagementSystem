package schoolmanagement;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Store<T extends Serializable> {
    private final Path file;

    public Store(String fileName) {
        this.file = Paths.get("data", fileName);
        try {
            Files.createDirectories(file.getParent());
        } catch (IOException e) {
            throw new RuntimeException("Could not create data folder.", e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<T> load() {
        if (!Files.exists(file)) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return (List<T>) in.readObject();
        } catch (EOFException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Warning: Could not read " + file + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(List<T> records) {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(records);
        } catch (IOException e) {
            System.out.println("Error saving " + file + ": " + e.getMessage());
        }
    }
}
