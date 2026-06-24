public class Task {
    //    private int taskId;
    private String taskName;
    private boolean taskStatus;

    public Task(String taskName) {
        this.taskName = taskName;
        this.taskStatus = false;
    }

    public String getTaskName() {
        return taskName;
    }

    public boolean isTaskStatus() {
        return taskStatus;
    }

    public void completedTask() {
        taskStatus = true;
    }

    @Override
    public String toString() {
        return taskName + " [" + (taskStatus ? "Completed" : "Pending") + "] ";
    }
}
