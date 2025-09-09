import EmployeeObjects.SalaryEmployee;
import java.math.RoundingMode;
SalaryEmployee emp = new SalaryEmployee("Steve", "Rodgers", 3781, "Sales", "Manager",
        64325);

public String calculateWeekleyPay(){
    double salary = emp.getSalary();
    salary = Math.round((salary/52.00)*100.0)/100.0;
    return String.valueOf(salary);
}

public String holidayBonus(){
    double salary = emp.getSalary();
    double x = Math.round((salary * .03365)*100.0)/100.0;
    return String.valueOf(x);
}
void main() {
    System.out.println(calculateWeekleyPay());
    System.out.println(holidayBonus());
}