class Student extends Person{
    int marks;
    public Student(String name,int age,int marks) {
        super(name,age);
        this.marks=marks;
    }
    void dispaly(){
        super.dispaly();
        System.out.println("Mark of the student "+marks);
    }
    
}
public class Person {
    String name;
    int age;
    public Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    void dispaly(){
        System.out.println("Student name: "+name+" and age of the student: ");
    }
    public static void main(String[] args) {
        Student s = new Student("Akashh",24,75);
        s.dispaly();
    }    
}