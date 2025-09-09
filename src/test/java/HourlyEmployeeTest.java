import EmployeeObjects.HourlyEmployee;

HourlyEmployee emp = new HourlyEmployee("Tony", "Stark", 5749, "Service", "Lead Service Manager",
        32.85);

public void increaseHours(double h){
    if(h < 0){
        h *= -1;
        emp.increaseHours(h);
    }
    else{
        emp.increaseHours(h);
    }
}

public void annualRaise(){
    double w = emp.getWage();
    double temp = (((w *.05) + w)*100.00)/100.00;
    emp.setPay(temp);
}

public void calculateWeeklyPay(){
    double wage = emp.getWage();
    double hours = emp.getHoursWorked();
    double pay = 0.00;

    if(hours > 40){
        pay = (((40 * wage + (wage * 1.5 * (hours-40))))*100.00)/100.00;
        emp.setPay(pay);
    }
    else{
        pay = ((wage * hours)*100.00)/100.00;
        emp.setPay(pay);
    }
}
void main() {
    increaseHours(-45);
    calculateWeeklyPay();
    //annualRaise();
    System.out.println(emp.toString());

}