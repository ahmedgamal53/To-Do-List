import java.util.Scanner;

public class ConsoleUI {
    private TaskService service = new TaskService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n1- Add Task");
            System.out.println("2- Update Task");
            System.out.println("3- Remove Task");
            System.out.println("4- Show Tasks");
            System.out.println("5- Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();
                    if (title.trim().isEmpty()) {
                        System.out.println("Task cannot be empty! Please enter a valid task.");
                    } else {
                        service.addTask(title);
                    }
                    break;
                case 2:
                    if (!service.hasTasks()) {
                        System.out.println("No tasks available ");
                        break;
                    }
                    service.printTasks();
                    int index;
                    while (true) {
                        System.out.print("Enter task number to update: ");
                        if (scanner.hasNextInt()) {
                            index = scanner.nextInt();
                            scanner.nextLine();
                            if (service.isValidIndex(index)) {
                                break;
                            } else {
                                System.out.println("Task not found  Try again.");
                            }
                        } else {
                            System.out.println("Please enter a valid number.");
                            scanner.next();
                        }
                    }
                    System.out.print("Enter new task title: ");
                    String newTitle = scanner.nextLine();
                    service.updateTask(index, newTitle);
                    break;
                case 3:
                    service.printTasks();
                    System.out.print("Enter task index: ");
                    service.removeTask(scanner.nextInt());
                    break;
                case 4:
                    service.printTasks();
                    break;
                case 5:
                    System.out.print("Thanks for using the program! ");
                    return;
            }
        }
    }
}