import java.util.*;

class Employee {

    int id;
    String name;
    String role;
    int salary;

    Employee(int id,String name,String role,int salary){
        this.id=id;
        this.name=name;
        this.role=role;
        this.salary=salary;
    }
    void display(){
        System.out.println("id: "+id+" name: "+name+" role: "+role+" salary: "+salary);

    }
}

public class Streamapis {
      static Scanner se=new Scanner(System.in);
      static  ArrayList <Employee> Employees = new ArrayList<>();
      static  void addstundent(){
        System.out.print("enter id:");
        int id = se.nextInt();
        System.out.println("enter name:");
        String name =se.next();
        System.out.println("enter role:");
        String role =se.next();
        System.out.println("enter salary:");
        int salary= se.nextInt();
        Employee e=new Employee(id, name, role, salary);
        Employees.add(e);
        System.out.println("Employee added successfully");
     }
     static void updatestundent() {

        
        }
        static  void readstundent(){
        for(Employee i: Employees){
            i.display();
        }
        // System.out.println("hi");
        }
        static void deletestundent() {

            System.out.print("Enter employee id to delete: ");
            int id = se.nextInt();

            boolean removed = Employees.removeIf(n -> n.id == id);

            if (removed) {
            System.out.println("Employee deleted successfully");
            } else {
            System.out.println("Employee not found");
         }
}
    public static void main(String[] args) {
       int choice;
       do {
        System.out.println("Employee mangment system");
        System.out.println("1.add student");
        System.out.println("2.dispaly employee details");
        System.out.println("3. delete employee details");
        System.out.println("3.exit");
        System.out.print("Enter your choice :");
        choice =se.nextInt();
        switch (choice) {
            case 1:
             addstundent();   
                break;
            case 2:
            readstundent();
                break;
            case 3:
               deletestundent();
               break;    
            default:
                break;
        }
       } while (choice!=4);     
    }
}