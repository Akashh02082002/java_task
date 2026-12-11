public class Email {
    public static void main(String[] args) {
      Not n = new Not();
      n.personA();
      n.personB();
      n.personC();  
    }
}

abstract class Person{
    abstract void personA();
    abstract void personB();
    abstract void personC();
}

class Not extends Person{
    void personA(){
        System.out.println("for personA is mail sended");
    }
    void personB(){
        System.out.println("for personB is mail sended");
    }
    void personC(){
        System.out.println("for person is mail sended");
    }
}