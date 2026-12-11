import java.util.*;  
class Student{   
    int id;   
    String name;   
    int age;     
    Student(int id,String name,int age){     
        this.id=id;     
        this.name=name;    
        this.age=age;   
    }    
    void display(){     
        System.out.println("id "+id+" name "+name+" age "+age);   
    }   
}    
public class Arraylist {     
    static void displayStudens(ArrayList<Student> users){          
        for( Student s:users){             
            s.display();          
        }     
    }       
    static void YearOfborn(ArrayList<Student> users){          
        for( Student s:users){             
            int birthYear=2026-s.age;             
            System.out.println("Student Born Year is "+birthYear);          
        }     
    }           
    public static void main(String[] args) {       
        ArrayList<Student> Students=new ArrayList<>();        
        Students.add(new Student(1,"krishna",25));       
        Students.add(new Student(2,"akashh",25));       
        Students.add(new Student(3,"Balaji",25));       
        Students.add(new Student(4,"kumar",24));       
        Students.add(new Student(5,"ajay",20));       
        Students.add(new Student(6,"kandhan",29));       
        Students.add(new Student(7,"santhosh",35));        
        displayStudens(Students);       
        System.out.println("---------------------------");       
        YearOfborn(Students);     
    } 
}