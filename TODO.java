import java.text.SimpleDateFormat;
import java.util.*;

public class TODO {

    // Update the userChoice function below
    public static String userChoice(int choice, ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, Scanner scanner) {
        if (choice == 1) {
            System.out.print("Enter task name: ");
            String taskName = scanner.nextLine();

            System.out.print("Enter deadline (DD-MM-YYYY): ");
            String deadline = scanner.nextLine();

            addTask(taskNames, taskDeadlines, taskName, deadline);
        } else if (choice == 2) {
            // Check if there are tasks to delete
           if (taskNames.isEmpty()) {
    System.out.println(" No tasks available. ");
    return "";
}
            
                displayTasks(taskNames,taskDeadlines);

       
            // Display existing tasks before asking for deletion


            System.out.print("Enter task number to delete: ");

            int taskNumber = Integer.parseInt(scanner.nextLine());
        // }

            deleteTask(taskNames, taskDeadlines, taskNumber);
        
        } else if (choice == 3) {
            displayTasks(taskNames, taskDeadlines);
        } else if (choice == 4) {
            return "Exiting application. Goodbye!";
        } else {
            System.out.println("Invalid choice!\n");
        }

        return null;
    }

    // Task - Implement the deleteTask method
    // --------------------------------------------------------------------
   public static void deleteTask(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, int taskNumber) {
    // 1. Validate if taskNumber is invalid
    if (taskNumber < 1 || taskNumber > taskNames.size()) {
        System.out.println(" Invalid task number! ");
        return;
    }

    // 2. Convert 1-based index to 0-based ArrayList index
    int index = taskNumber - 1;

    // 3. Remove task from both ArrayLists
    String removedTask = taskNames.remove(index);
    taskDeadlines.remove(index);

    // 4. Print confirmation message
    System.out.println(" Task '" + removedTask + "' deleted successfully! ");
}
    // --------------------------------------------------------------------

    public static void displayTasks(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines) {
        if (taskNames.isEmpty()) {
            System.out.println("No tasks available.\n");
            return;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        System.out.println("\nYour Tasks:");

        for (int i = 0; i < taskNames.size(); i++) {
            String formattedDeadline = dateFormat.format(taskDeadlines.get(i));
            System.out.println((i + 1) + ". " + taskNames.get(i) + " - Deadline: " + formattedDeadline);
        }

        System.out.println();
    }

    public static void addTask(ArrayList<String> taskNames, ArrayList<Date> taskDeadlines, String taskName, String deadline) {
        Date deadlineDate = validateDate(deadline);
        if (deadlineDate != null) {
            taskNames.add(taskName);
            taskDeadlines.add(deadlineDate);
            System.out.println("Task added successfully!\n");
        }
    }

    public static Date validateDate(String deadline) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        dateFormat.setLenient(false);

        try {
            Date date = dateFormat.parse(deadline);
            return date;
        } catch (Exception e) {
            System.out.println("Invalid date format! Please enter the deadline in DD-MM-YYYY format.\n");
            return null;
        }
    }

    public static void main(String[] args) {
        // Two ArrayLists to store tasks and deadlines separately
        ArrayList<String> taskNames = new ArrayList<>();
        ArrayList<Date> taskDeadlines = new ArrayList<>();
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the To-Do List Application!");

        while (true) {
            System.out.println("Choose one operation:");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(scanner.nextLine());
            String value = userChoice(choice, taskNames, taskDeadlines, scanner);

            if ("Exiting application. Goodbye!".equals(value)) {
                System.out.println(value);
                break;
            }
        }

        scanner.close();
    }


}