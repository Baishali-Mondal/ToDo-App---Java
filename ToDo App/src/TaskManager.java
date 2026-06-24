import java.util.ArrayList;

public class TaskManager {
    ArrayList<Task> task = new ArrayList<>();
    public void deleteTask(int taskNum) {
        if(taskNum<1 || taskNum>task.size()){
            System.out.println("Invalid task number");
            return;
        }
        task.remove(taskNum - 1);
        System.out.println("Task deleted successfully");
    }

    public void updateTask(int taskNum) {
        if(taskNum<1 || taskNum>task.size()){
            System.out.println("Invalid task number");
            return;
        }
            task.get(taskNum-1).completedTask();
            System.out.println("Task Accomplished");
    }

    public void viewTask() {
        if(task.isEmpty()) {
            System.out.println("No task available");
            return;
        }
        System.out.println("============TO-DO List===========" );
        for( int i=0; i<task.size(); i++){
            System.out.println((i+1) +"  : " +task.get(i));
        }
        System.out.println("=================================");
    }

    public void addTask(String tName) {

        if(tName.isEmpty()){
            System.out.println("Please enter a valid task");
            return;
        }
//        else {
            task.add(new Task(tName));
            System.out.println("Task Added Successfully !!");
//        }
    }

    public void displayMenu() {
        System.out.println();
        System.out.println("******* TO-DO APP *******");
        System.out.println("MENU LIST");
        System.out.println("1. Add a Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Update your Task");
        System.out.println("4. Delete your Task");
        System.out.println("5. Exit");
        System.out.println();
    }
}
