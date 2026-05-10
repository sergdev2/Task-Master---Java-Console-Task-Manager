package projects;

import java.io.*;
import java.util.ArrayList;

public class ToSave {

    private static final String FILE_NAME = "tasks.dat";

    public static void saveTasks(ArrayList tasks) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(tasks);
        } catch (Exception e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public static ArrayList loadTasks() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (ArrayList) ois.readObject();
        } catch (Exception e) {
            System.out.println("No saved file found. Starting refresh");
            return new ArrayList<>();
        }
    }

    public static void resetStorage() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            file.delete();
            System.out.println("Storage reset. File deleted.");
        }
    }
}
