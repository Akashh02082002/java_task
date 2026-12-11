class Manager extends Employee{

    int salary;
    int bonus;

    public Manager(int id,String name,int salary,int bonus) {
        super(id,name);
        this.salary=salary;
        this.bonus=bonus;        
    }
    void display(){
        super.dispaly();
        System.out.println("Salary is "+salary+" and bonus is "+ bonus);
        System.out.println("total salary is "+ (salary+bonus));
    }
}

public class Employee {
    int id;
    String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
     void dispaly(){
        System.out.println("Employee id "+id+ " and name of the employee "+ name);
     }
    public static void main(String[] args) {
        Manager m = new Manager(01,"akashh",25000,10000);
        m.display();
    }
    
}