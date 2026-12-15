class Employee{
    public void calculatesalary(){
        System.out.println("to calculate salary");
    }
}

class Manager extends Employee{
    public void calculatesalary(double amount){
        System.out.println("Manager salary is "+amount);
    }
}

class Developer extends Employee{
    public void calculatesalary(double amount){
        System.out.println("Developer salary is "+amount);
    }
}

public class Company {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.calculatesalary(35000.00);

        Developer c = new Developer();
        c.calculatesalary(25000.00);
    }

}