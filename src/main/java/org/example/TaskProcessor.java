package org.example;

public class TaskProcessor {

    // Simulates a fast task taking 200 milliseconds
    public String processFastTask() throws InterruptedException {
        Thread.sleep(200);
        return "Fast task completed";
    }

    // Simulates a slow task taking 2 seconds (2000 milliseconds)
    public String processSlowTask() throws InterruptedException {
        Thread.sleep(2000);
        return "Slow task completed";
    }

    // Simulates an infinite loop / hung process
    public void runInfiniteTask() {
        while (!Thread.currentThread().isInterrupted()) {
            // Simulating stuck execution
        }
    }
}
