package org.aopdemo.AOPDemo.aspect;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Runner implements CommandLineRunner {
    private final DemoServiceUsingCustomAnnotationLogExecutionTime demoServiceUsingCustomAnnotationLogExecutionTime;

    public Runner(DemoServiceUsingCustomAnnotationLogExecutionTime demoServiceUsingCustomAnnotationLogExecutionTime) {
        this.demoServiceUsingCustomAnnotationLogExecutionTime = demoServiceUsingCustomAnnotationLogExecutionTime;
    }


    @Override
    public void run(String @NonNull ... args) throws Exception {
        demoServiceUsingCustomAnnotationLogExecutionTime.doSomething();

    }
}
