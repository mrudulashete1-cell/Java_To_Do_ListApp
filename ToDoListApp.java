import java.util.LinkedList;
import java.util.Scanner;

// Class to represent a To-Do Item
class ToDoItem {
    private String taskName;
    private boolean completed;

    public ToDoItem(String taskName) {
        this.taskName = taskName;
        this.completed = false;
    }

    public String getTaskName() {
        return taskName;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        return (completed ? "[Completed] " : "[Pending] ") + taskName;
    }
}

// Main To-Do List Application
public class ToDoListApp {

    private LinkedList<ToDoItem> todoList = new LinkedList<>();

    // Add Task
    public void addTask(String taskName) {
        todoList.add(new ToDoItem(taskName));
        System.out.println("Task added successfully!");
    }

    // Remove Task
    public void removeTask(int index) {
        if (index >= 0 && index < todoList.size()) {
            todoList.remove(index);
            System.out.println("Task removed successfully!");
        } else {
            System.out.println("Invalid task number!");
        }
    }

    // Display Tasks
    public void displayTasks() {
        if (todoList.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n===== TO-DO LIST =====");
        for (int i = 0; i < todoList.size(); i++) {
            System.out.println((i + 1) + ". " + todoList.get(i));
        }
    }

    // Mark Task as Completed
    public void markTaskCompleted(int index) {
        if (index >= 0 && index < todoList.size()) {
            todoList.get(index).markCompleted();
            System.out.println("Task marked as completed!");
        } else {
            System.out.println("Invalid task number!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ToDoListApp app = new ToDoListApp();

        int choice;

        do {
            System.out.println("\n===== TO-DO LIST MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Mark Task as Completed");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task name: ");
                    String task = sc.nextLine();
                    app.addTask(task);
                    break;

                case 2:
                    app.displayTasks();
                    System.out.print("Enter task number to remove: ");
                    int removeIndex = sc.nextInt();
                    app.removeTask(removeIndex - 1);
                    break;

                case 3:
                    app.displayTasks();
                    break;

                case 4:
                    app.displayTasks();
                    System.out.print("Enter task number to mark completed: ");
                    int completeIndex = sc.nextInt();
                    app.markTaskCompleted(completeIndex - 1);
                    break;

                case 5:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}