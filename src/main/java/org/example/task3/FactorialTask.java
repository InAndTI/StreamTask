package org.example.task3;

import java.util.Objects;
import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask {
    private int n;

    public FactorialTask(int n){
        this.n = n;
    }
    @Override
    protected Long compute() {
        if(n<=1){
            return 1L;
        }
        FactorialTask factorialTask = new FactorialTask(n-1);
        factorialTask.fork();

        return n * (Long)factorialTask.join();
    }
}
