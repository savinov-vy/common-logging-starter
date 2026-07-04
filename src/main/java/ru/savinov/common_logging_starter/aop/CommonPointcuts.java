package ru.savinov.common_logging_starter.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class CommonPointcuts {

    /**
     * @within - check annotation on the class level
     */
    @Pointcut("@within(org.springframework.stereotype.Controller)")
    public void isControllerLayer() {
    }

    /**
     * within - check annotation on the class level
     */
    @Pointcut("within(ru..*.service.*Service)")
    public void isServiceLayer() {
    }



}
