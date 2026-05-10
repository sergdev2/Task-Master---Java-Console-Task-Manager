package projects;

import java.util.ArrayList;

public class LogicProject {

    private ArrayList<Tasks> tasks;
    private int id = 1;

    public LogicProject() {
        tasks = ToSave.loadTasks();

        if (!tasks.isEmpty()) {
            id = tasks.get(tasks.size() - 1).getId() + 1;
        }
    }

    public void addTask(String title) {
        for (Tasks t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Task already exists!");
                return;
            }
        }
        
        Tasks task = new Tasks(id, title);
        id++;
        tasks.add(task);
        ToSave.saveTasks(tasks);

    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("EMPTY LIST.");
            return;
        }

        System.out.println();
        System.out.println("«««««««««««««««««««««««« Tasks List ««««««««««««««««««««««««");
        for (Tasks t : tasks) {
            System.out.println(t);
            System.out.println("_______________________________________________________________");
        }
    }

    public void markCompleted(int id) {
        for (Tasks t : tasks) {
            if (t.getId() == id) {
                t.markCompleted();
                ToSave.saveTasks(tasks);
                return;
            }
        }
    }

    public void removeTask(int id) {
        if (tasks.isEmpty()) {
            System.out.println("ERROR EMPTY LIST!!");
            return;
        }
        tasks.removeIf(t -> t.getId() == id);
        ToSave.saveTasks(tasks);
        System.out.println("Removed task.");
    }

    public void resetList() {
        if (tasks.isEmpty()) {
            System.out.println("The list is already empty.");
            return;
        }

        tasks.clear();
        id = 1;  // Reset o contador para 1
        ToSave.saveTasks(tasks);
        System.out.println("Task list has been reset.");

    }
}
