import EmployeeObjects.CommissionEmployee;
CommissionEmployee emp = new CommissionEmployee("Clint", "Barton", 6847, "Sales", "Customer Representative", .0265);

public void increaseSales(double s){
    if(s < 0){
        s *= -1;
        emp.increaseSales(s);
    }
    else{
        emp.increaseSales(s);
    }
}

public double holidayBonus(){
    return 0.0;
}

public void annualRaise(){
    double temp = emp.getRate() + .002;
    emp.setPay(temp);
}
void main() {
    increaseSales(-205);
    annualRaise();
    annualRaise();
    System.out.println(emp.toString());
}