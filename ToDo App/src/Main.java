import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager toDo = new TaskManager();

        while (true) {
            toDo.displayMenu();

            System.out.print("Enter your choice : ");

            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, Please enter a number");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Enter your Task : ");
                    String tname = sc.nextLine().toUpperCase();
                    toDo.addTask(tname);
                    break;
                case 2:
                    toDo.viewTask();
                    break;
                case 3:
                    try {
                        System.out.println("Enter task number : ");
                        int taskNum = Integer.parseInt(sc.nextLine());
                        toDo.updateTask(taskNum);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid task number");
                        int taskNum = Integer.parseInt(sc.nextLine());
                        toDo.updateTask(taskNum);
                    }
                    break;
                case 4:
                    try {
                        System.out.println("Enter task number : ");
                        int num = Integer.parseInt(sc.nextLine());
                        toDo.deleteTask(num);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid task number");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
