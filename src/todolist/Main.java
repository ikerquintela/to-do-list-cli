package todolist;
import java.util.ArrayList;import java.util.Scanner;

public class Main {
    static ArrayList<String> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option = 0;
        while (option != 4) {
            showMenu();
            option = scanner.nextInt();
            scanner.nextLine(); //Clean buffer
            switch (option) {
                case 1:
                    addTask();
                    break;
                case 2:
                    showTasks();
                    break;
                case 3:
                    deleteTask();
                    break;
                case 4:
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid option!");
                    break;
            }
        }
    }

    static void showMenu() {
        System.out.println("===== TO DO LIST =====");
        System.out.println("1. Add task");
        System.out.println("2. Show tasks");
        System.out.println("3. Delete task");
        System.out.println("4. Exit");
    }

    static void addTask() {
        System.out.print("Task name: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("Task added correctly! ");
    }

    static void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks avaible");
        } else {
            System.out.println("\n===== TASKS =====");
            for (int i = 0; i < tasks.size();i++) {
                System.out.printf("%d. %s%n", i+1, tasks.get(i));
            }
            System.out.println("\n=================\n");
        }
    }
    static void deleteTask() {
        if (!tasks.isEmpty()) {
            System.out.print("Task number to delete: ");
            int taskNumber = scanner.nextInt();
            scanner.nextLine();
            if (taskNumber > 0 && taskNumber <= tasks.size()) {
                tasks.remove(taskNumber - 1);
                System.out.println("Task deleted!");
            } else {
                System.out.println("Task not found");
            }
        }
    }
}
