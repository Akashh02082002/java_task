
import javax.swing.AbstractAction;

public class Atmmini {
    public static void main(String[] args) {
       Teacher t = new Teacher();
       t.display();
    }
}
abstract class Student{
    abstract void  display();
}
class Teacher extends Student{
    // @Override
    void display(){
        System.out.println("hello");
    }
}