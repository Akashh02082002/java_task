import java.util.*;
import java.util.stream.Collectors;

class Employee{
  int empid;
  String empname;
  String empdept;
  int salary;

  Employee(int empid,String empname,String empdept,int salary){
    this.empid=empid;
    this.empname=empname;
    this.empdept=empdept;
    this.salary=salary;
  }
}

public class Employeestreams {
    public static void main(String[] args) {
      List <Employee> emp = Arrays.asList(new Employee(100,"Akashh","developer",80000),new Employee(101,"krishna","testing",75000),new Employee(102,"Gokul","Devops",55000),new Employee(103,"Aakash","datascience",52000),new Employee(104,"Balaji","developer",75000),new Employee(105,"kandha","developer",78000));
      List<String> employee_names= emp.stream().filter(n->n.empdept.equals("developer")).map(n->n.empname).toList();
      System.out.println(employee_names);
      List<Integer> employee_salary = emp.stream().filter(n->n.salary > 70000).map(n->n.salary).toList();
      System.out.println(employee_salary);
    //   List<Object> 

    }
}