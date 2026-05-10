package projects;

import java.util.Scanner;

public class TasksMain {

    public static void main(String[] args) {

        LogicProject maneger = new LogicProject();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("********************* MENU PROJECT *********************");
            System.out.println("""
                               1 - Add new task on the list. 
                               2 - Complete task. 
                               3 - Remove item on the list. 
                               4 - List Tasks
                               5 - Reset the list
                               6 - Exit...""");
            System.out.println("Make your choice: ");
            int choice = scanner.nextInt();

            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("How many tasks do you want to add: ");
                    int add = scanner.nextInt();
                    System.out.println("DEBUG: add = " + add);  // Debug

                    scanner.nextLine();
                    for (int i = 0; i < add; i++) {
                        System.out.print("Task " + (i + 1) + " title: ");
                        String title = scanner.nextLine().trim();
                        System.out.println("DEBUG: title = '" + title + "'");  // Debug
                        maneger.addTask(title);
                        System.out.println("DEBUG: Task added. Total tasks: ");  // Debug
                    }
                }
                case 2 -> {
                    System.out.println("Input the id of the task you want to complete: ");
                    int id_task = scanner.nextInt();

                    maneger.markCompleted(id_task);
                }
                case 3 -> {
                    System.out.println("Input the id of the task you want to remove: ");
                    int removeId = scanner.nextInt();

                    maneger.removeTask(removeId);
                }
                case 4 ->
                    maneger.listTasks();
                case 5 -> 
                    maneger.resetList();
                case 6 -> {
                    System.out.println("Always come back!!");
                    return;
                }
                default ->
                    System.out.println("Invalid input, try again!");
            }
        }
    }
}
