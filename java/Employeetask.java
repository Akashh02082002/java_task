import java.util.*;
import java.util.stream.Collectors;
class Employee{
    Integer empid;
    String empname;
    String empdept;
    Integer salary;
    Integer age;

    public Employee(Integer empid, String empname, String empdept, Integer salary, Integer age) {
        this.empid = empid;
        this.empname = empname;
        this.empdept = empdept;
        this.salary = salary;
        this.age = age;
    }
    void display1() {
        System.out.println(
            "ID: " + empid +
            ", Name: " + empname +
            ", Department: " + empdept +
            ", Salary: " + salary +
            ", Age: " + age
        );
    }

}

public class Employeetask {
    public static void main(String[] args) {

        List<Employee> emp = Arrays.asList(new Employee(100,"Akashh","developer",45000,24),
                                            new Employee(101,"krishna","testing",41000,24),
                                            new Employee(102,"Gokul","Devops",35000,22),
                                            new Employee(103,"Aakash","datascience",35000,22),
                                            new Employee(104,"Balaji","developer",41000,22),
                                            new Employee(105,"kandha","developer",39000,25));

        // emp.stream().filter(n->n.salary>40000).forEach(e->e.display1());   
        List<Employee> result1 = emp.stream()
            .filter(e -> e.salary > 40000)
            .collect(Collectors.toList());
            // .forEach(System.out::println)
            result1.forEach(e -> System.out.println(
            "ID: " + e.empid +
            ", Name: " + e.empname +
            ", Department: " + e.empdept +
            ", Salary: " + e.salary +
            ", Age: " + e.age));
            
        List<String> result2 = emp.stream()
        .map(n->n.empname).collect(Collectors.toList());
        System.out.println(result2);

        List<Employee> result3 = emp.stream()
        .filter(n->n.empdept.equals("developer")).collect(Collectors.toList());
        System.out.println();
        result3.forEach(n -> System.out.println(
            "ID: " + n.empid +
            ", Name: " + n.empname +
            ", Department: " + n.empdept +
            ", Salary: " + n.salary +
            ", Age: " + n.age));
        // System.out.println(result3);
        List<Employee> result4 = emp.stream()
        .sorted(Comparator.comparing(n->n.salary)).collect(Collectors.toList());
        System.out.println();
        result4.forEach(n -> System.out.println(
            "ID: " + n.empid +
            ", Name: " + n.empname +
            ", Department: " + n.empdept +
            ", Salary: " + n.salary +
            ", Age: " + n.age));

        // List<Employee> result5 = emp.stream()
        // .sorted(Comparator.comparing(Employee n-> n.salary).reversed()).collect(Collectors.toList());
        // System.out.println();
        // result5.forEach(n -> System.out.println(
        //     "ID: " + n.empid +
        //     ", Name: " + n.empname +
        //     ", Department: " + n.empdept +
        //     ", Salary: " + n.salary +
        //     ", Age: " + n.age));
        System.out.println();
        emp.stream()
        .sorted(Comparator.comparing((Employee n) -> n.salary).reversed())
       .forEach(n -> System.out.println(
        n.empid + " " + n.empname + " " +
        n.empdept + " " + n.salary + " " + n.age
        ));

        long count = emp.stream().filter(n->n.empdept.equals("developer")).count();
        System.out.println(count);

        emp.stream().filter(n->n.age>23).map(n->n.empname).forEach(System.out::println);

        long total=emp.stream().map(n->n.salary).reduce(0,(a,b)->a+b);
        System.out.println(total);
        
        Employee high = emp.stream().reduce((a,b)->a.salary>b.salary? a:b).get();
        System.out.println(high.salary);

        Employee low = emp.stream().reduce((a,b)->a.salary<b.salary? a:b).get();
        System.out.println(low.salary);

        long tot = emp.stream().filter(n->n.empdept.equals("developer")).map(n->n.salary).reduce(0,(a,b)->a+b);
        long counts = emp.stream().filter(n->n.empdept.equals("developer")).count();
        System.out.println((tot/counts));

        emp.stream()
        .sorted((a, b) -> b.salary.compareTo(a.salary))
        .limit(3)
        .forEach(n -> {
        System.out.println("Employee ID: " + n.empid);
        System.out.println("Employee Name: " + n.empname);
        System.out.println("Department: " + n.empdept);
        System.out.println("Salary: " + n.salary);
        System.out.println("Age: " + n.age);
        System.out.println("----------------------");
    });
    System.out.println();
      Map<String, List<Employee>> result = emp.stream()
    .collect(Collectors.groupingBy(n -> n.empdept));

     result.forEach((dept, employees) -> {
    System.out.println("Department: " + dept);

    employees.forEach(n -> {
        System.out.println("Employee ID: " + n.empid);
        System.out.println("Employee Name: " + n.empname);
        System.out.println("Salary: " + n.salary);
        System.out.println("Age: " + n.age);
        System.out.println("--------------------");
    });
    });
    
        Map<String, Long> resul=emp.stream()
        .collect(Collectors.groupingBy(n->n.empdept,Collectors.counting()));

        resul.forEach((d,c)->{
            System.out.println("Department: "+d);
            System.out.println("Employees count: "+c);
            System.out.println("--------------------");
        });

        emp.stream().filter(n->n.empname.startsWith("A")).forEach(n->{
            System.out.println("Employee id: "+n.empid);
            System.out.println("Employee name: "+n.empname);
            System.out.println("Employee department: "+n.empdept);
            System.out.println("Employee salary: "+n.salary);
            System.out.println("Employee age: "+n.age);
        });

        List<String> names = emp.stream()
        .map(n->n.empname.toUpperCase()).collect(Collectors.toList());
        System.out.println(names);

        emp.stream()
        .filter(n -> n.salary >= 26000 && n.salary <= 60000)
        .forEach(n -> {
        System.out.println("Employee Name: " + n.empname);
        System.out.println("Salary: " + n.salary);
        System.out.println("--------------------");
        });

        Map<String, Optional<Employee>> results2 = emp.stream()
    .collect(Collectors.groupingBy(
        n -> n.empdept,
        Collectors.maxBy(
            Comparator.comparing(n -> n.salary)
        )
    ));

    results2.forEach((de, employee) -> {
    Employee e = employee.get();

    System.out.println("Department: " + de);
    System.out.println("Employee ID: " + e.empid);
    System.out.println("Employee Name: " + e.empname);
    System.out.println("Salary: " + e.salary);
    System.out.println("Age: " + e.age);
    System.out.println("----------------------");
    });

    Map<String, Double> results3 = emp.stream()
    .collect(Collectors.groupingBy(
        n -> n.empdept,
        Collectors.averagingInt(n -> n.salary)
    ));

    results3.entrySet().stream()
    .max(Map.Entry.comparingByValue())
    .ifPresent(n -> {
        System.out.println("Department: " + n.getKey());
        System.out.println("Average Salary: " + n.getValue());
    });

    }
    
}