package EmployeeObjects;


public class EmployeeAnnotations {

    @interface WeeklyPayCalculator{
        double p() default 0.0;
    }
}
