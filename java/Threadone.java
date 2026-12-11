// thread is a independent path of excution inside a program

class Mythread extends Thread {

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("thread1 : "+i);
            try{
                Thread.sleep(5000);

            }
            catch(InterruptedException e){
                System.out.println(e);
            }
            

        }
    }
}
class Mythread1 extends Thread {

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread2 : "+i);
            try{
                Thread.sleep(3000);

            }
            catch(InterruptedException e){
                System.out.println(e);
            }
            
            

        }
    }
}

public class Threadone {

    public static void main(String[] args) {
        Mythread t1 = new Mythread();
        
        Mythread1 t2 = new Mythread1();
        t1.start();
        t2.start();
    }
}
