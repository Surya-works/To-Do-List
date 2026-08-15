import java.io.Serializable;

public class TaskData implements Serializable {

    private static final long serialVersionUID = 1L;

    String task;
    boolean completed;
    String priority;

    public TaskData(
            String task,
            boolean completed,
            String priority
    ) {
        this.task = task;
        this.completed = completed;
        this.priority = priority;
    }
}