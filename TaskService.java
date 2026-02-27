import java.util.ArrayList;

public class TaskService {

    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title) {
        tasks.add(new Task(title));
        System.out.println("Task added successfully ");
    }

    public boolean isValidIndex(int index) {
        return index >= 0 && index < tasks.size();
    }

    public boolean updateTask(int index, String newTitle) {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available ");
            return false;
        }

        if (isValidIndex(index)) {
            tasks.get(index).setTitle(newTitle);
            System.out.println("Task updated successfully ");
            return true;
        } else {
            return false;
        }
    }

    public boolean removeTask(int index) {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available ");
            return false;
        }

        if (isValidIndex(index)) {
            tasks.remove(index);
            System.out.println("Task removed successfully ");
            return true;
        } else {
            return false;
        }
    }

    public void printTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available ");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(i + " - " + tasks.get(i));
        }
    }

    public boolean hasTasks() {
        return !tasks.isEmpty();
    }
}