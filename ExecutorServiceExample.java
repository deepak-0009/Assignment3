package generic; 
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceExample implements Runnable {
    private final int taskData;

    public ExecutorServiceExample(int taskData) {
        this.taskData = taskData;
    }
    public void run() {
        System.out.println("Task with data " + taskData +
                           " is running by " + Thread.currentThread().getName());
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Completed Task with data " + taskData);
    }
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.execute(new ExecutorServiceExample(101));
        executor.execute(new ExecutorServiceExample(202));
        executor.execute(new ExecutorServiceExample(303));

        executor.shutdown();
        System.out.println("All tasks submitted. Executor is shutting down.");
    }
}