package org.aopdemo.AOPDemo.aspect;


import org.aopdemo.AOPDemo.LogExecutionTime;
import org.springframework.stereotype.Service;

@Service
public class DemoServiceUsingCustomAnnotationLogExecutionTime {

    @LogExecutionTime
    public void doSomething() {
        try {
            Thread.sleep(3);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
