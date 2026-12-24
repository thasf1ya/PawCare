
package com.pawcare.storage;

import java.io.*;
import java.util.ArrayList;

public class FileStorage {

    public static final String PET_FILE =
            "data/pets.dat";

    public static final String VET_FILE =
            "data/veterinarians.dat";

    public static final String APPOINTMENT_FILE =
            "data/appointments.dat";

    // Create the data folder
    static {
        new File("data").mkdirs();
    }

    // Save objects into a file
    public static <T> void save(
            String fileName, ArrayList<T> records) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(fileName))) {

            output.writeObject(records);

        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Unable to save records: " + fileName, e);
        }
    }

    // Load objects from a file
    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> load(String fileName) {

        File file = new File(fileName);

        if (!file.exists()) {
            ArrayList<T> records = new ArrayList<>();
            save(fileName, records);
            return records;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(fileName))) {

            return (ArrayList<T>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException(
                    "Unable to load records: " + fileName, e);
        }
    }
}
