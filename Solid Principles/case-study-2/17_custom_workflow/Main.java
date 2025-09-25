import java.util.HashMap;
import java.util.Map;

interface Task {
  String getName();

  TaskResult execute(TaskContext context);
}


class TaskContext {
  private int retryCount;
  private int maxRetries;

  public int getRetryCount() {
    return retryCount;
  }

  public void setRetryCount(int retryCount) {
    this.retryCount = retryCount;
  }

  public int getMaxRetries() {
    return maxRetries;
  }

  public void setMaxRetries(int maxRetries) {
    this.maxRetries = maxRetries;
  }
}


class TaskResult {
  private boolean success;
  private String nextTask;

  public TaskResult(boolean success, String nextTask) {
    this.success = success;
    this.nextTask = nextTask;
  }

  public boolean isSuccess() {
    return success;
  }

  public String getNextTask() {
    return nextTask;
  }
}


class Workflow {
  private Map<String, Task> tasks = new HashMap<>();
  private String startTask;

  public Workflow(String startTask) {
    this.startTask = startTask;
  }

  public void addTask(Task task) {
    tasks.put(task.getName(), task);
  }

  public Task getTask(String name) {
    return tasks.get(name);
  }

  public String getStartTask() {
    return startTask;
  }
}


class WorkflowEngine {
  public void run(Workflow workflow, TaskContext context) {
    String currentTask = workflow.getStartTask();

    while (currentTask != null) {
      Task task = workflow.getTask(currentTask);
      TaskResult result = task.execute(context);

      if (!result.isSuccess() && context.getRetryCount() < context.getMaxRetries()) {
        context.setRetryCount(context.getRetryCount() + 1);
        continue;
      }

      currentTask = result.getNextTask();
    }
  }
}
