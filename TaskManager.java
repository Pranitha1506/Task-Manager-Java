import java.util.ArrayList;
import java.util.Scanner;

class Task {
    int id;
    String title;
    String dueDate;
    String status;

    Task(int id, String title, String dueDate) {
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
        this.status = "Pending";
    }

    void markCompleted() {
        this.status = "Completed";
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Due: " + dueDate + " | Status: " + status;
    }
}

public class TaskManager {
    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Task Manager =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> markTaskCompleted();
                case 4 -> deleteTask();
                case 5 -> System.out.println("Exiting Task Manager...");
                default -> System.out.println("Invalid choice, try again!");
            }
        } while (choice != 5);
    }

    static void addTask() {
        System.out.print("Enter Task ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Task Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Due Date (dd-mm-yyyy): ");
        String dueDate = sc.nextLine();

        tasks.add(new Task(id, title, dueDate));
        System.out.println("Task added successfully!");
    }

    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    static void markTaskCompleted() {
        System.out.print("Enter Task ID to mark as completed: ");
        int id = sc.nextInt();
        for (Task t : tasks) {
            if (t.id == id) {
                t.markCompleted();
                System.out.println("Task marked as completed!");
                return;
            }
        }
        System.out.println("Task not found.");
    }

    static void deleteTask() {
        System.out.print("Enter Task ID to delete: ");
        int id = sc.nextInt();
        for (Task t : tasks) {
            if (t.id == id) {
                tasks.remove(t);
                System.out.println("Task deleted successfully!");
                return;
            }
        }
        System.out.println("Task not found.");
    }
}
