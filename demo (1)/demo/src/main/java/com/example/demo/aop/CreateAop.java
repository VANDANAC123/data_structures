package com.example.demo.aop;

import com.example.demo.Entity.Employee;
import com.example.demo.service.EmployeeService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CreateAop {

    static Logger logger =LoggerFactory.getLogger(EmployeeService.class);

    @Before ("execution(* com.example.demo.controller.*.*(..))")
    public void controllerBeforeCall1(JoinPoint joinPoint){
        System.out.println("Controller method is called for "+ joinPoint.getSignature().getName() + " before " + joinPoint.getSignature().getDeclaringTypeName());
    }

    @After("execution(* com.example.demo.controller.*.*(..))")
    public void controllerAfterCall(JoinPoint joinPoint){
        System.out.println("Controller method is called for "+ joinPoint.getSignature().getName() + " after " + joinPoint.getSignature().getDeclaringType());
    }

    @Around("execution(* com.example.demo.controller.*.*(..))")
    public Object controllerAroundCall(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("Controller method is called before " + proceedingJoinPoint.getSignature().getName());
        Object employee = proceedingJoinPoint.proceed();
        // if we wont write proceed here the service class logic will not be executed.
        System.out.println("Controller method is called after " + proceedingJoinPoint.getSignature().getName());
        return employee;
    }

        @Around(value="execution(com.example.demo.Entity.Employee com.example.demo.service.*Service.*(int))")
        // we can use this to catch exception and also to proceed for further execution of method.
        // to use .proceed() is to proceed further for exection of method EX: we call this advice on service class of any method ,the logic in
        // that method calls other method to proceed for that we use proceed() method here.
        public Object serviceAroundCall(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
            try {
                Object[] value = proceedingJoinPoint.getArgs();
                for (Object obj : value) {
                    logger.info("Service method is called with arguments: " + obj);
                  //  System.out.println("Service method is called with arguments: " + obj);
                }
                logger.info("Service method is called before " + proceedingJoinPoint.getSignature().getName());
               // System.out.println("Service method is called before " + proceedingJoinPoint.getSignature().getName());
                Object obj = proceedingJoinPoint.proceed();
                logger.info("Service method is called after " + proceedingJoinPoint.getSignature().getName());
               // System.out.println("Service method is called after " + proceedingJoinPoint.getSignature().getName());
                return obj;
            } catch (Exception ex) {
                logger.info("Exception occurred in service method: " + ex.getMessage() + " " + proceedingJoinPoint.getSignature().getName());
              //  System.out.println("Exception occurred in service method: " + ex.getMessage() + " " + proceedingJoinPoint.getSignature().getName());
                return ex;
            }
        }

        @AfterThrowing(pointcut="execution(* com.example.demo.service.*.*(..))", throwing = "exc")
        // if we are sure when the method throws exception , the value for paramter throwing show be same as the throwable so that
        // it can catch the exception coming from the jointpoint .
        public void throwError(JoinPoint jointPoint,Throwable exc){
        logger.info("Throwing error in AOP" + jointPoint.getSignature().getName() + " " + jointPoint.getArgs() +"" +exc.getMessage() );
        }

         @AfterReturning(pointcut = "execution(* com.example.demo.service.*.*(int))", returning = "value")
        // @after will be called even when the exeption throws ,something like finally
        // the returning value should be same as the afterReturningcalled  return type
        // this will be called when the method in service executes successfully and we need to process that return value further.
         public void afterReturningCalled1(JoinPoint joinPoint , Employee value){
            Object[] obj= joinPoint.getArgs();
            Object value1 = new Object();
            for(Object id : obj){
                 value1=id;
                logger.info("the argument provided for service is "+ id);
            }
        logger.info("After returning from AOP " + joinPoint.getSignature().getName() + "argument is "+ value1 + " returned value is: " + value.getName() + " " + value.getEmail() + " " + value.getId());
        }



    @AfterReturning(pointcut ="within(@com.example.demo.customAnnotation.MyNewCustomAnnotation *)", returning = "value")
    // at class level we use pointcut ="within(@com.example.demo.customAnnotation.MyNewCustomAnnotation *)"
    // at method level we use pointcut = "@annotation(com.example.demo.customAnnotation.MyNewCustomAnnotation)"
    // for controller ResponseEntity<Employee>
    // for service Employee
    public void afterReturningCalled(JoinPoint joinPoint, Employee value) {
        Object[] obj = joinPoint.getArgs();
        Object value1 = new Object();
        for (Object id : obj) {
            value1 = id;
            logger.info("The argument provided for service is " + id);
        }
        logger.info("After returning from AOP " + joinPoint.getSignature().getName() + " argument is " + value1 + " returned value is: " + value.getName() + " " + value.getEmail() + " " + value.getId());
    }

    // @Before ("@annotation(com.example.demo.customAnnotation.MyNewCustomAnnotation)") method level
    @Before ("within(@com.example.demo.customAnnotation.MyNewCustomAnnotation *) && execution(* com.example.demo.service.*.*(int))" ) // class level
    public void controllerBeforeCall(JoinPoint joinPoint){
        System.out.println("Service method is called for "+ joinPoint.getSignature().getName() + " before " + joinPoint.getSignature().getDeclaringTypeName());
    }


}
