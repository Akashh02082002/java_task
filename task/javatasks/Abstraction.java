abstract class Teacher{
    abstract  void name();
    abstract void age();
}

class Student extends Teacher
{
    void name(){
        System.out.println("dispaly1");
    }
    void age(){
        System.out.println("display");
    }
}
public class Abstraction {
    public static void main(String[] args) {
        Student s =new Student();
        s.name();
        s.age();
    }
}