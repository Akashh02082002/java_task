class Thread1 implements Runnable{
    public void run(){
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
class Thread2 implements Runnable{
    public void run(){
        for (int i = 0; i < 5; i++) {
            System.out.println("thread2 : "+i);
            try{
                Thread.sleep(5000);

            }
            catch(InterruptedException e){
                System.out.println(e);
            }
    }
    }

}
public class Threadtwo {
    public static void main(String[] args){

        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        Thread th1 = new Thread(t1);
        Thread th2 = new Thread(t2);
        th1.start();
        try{
            th1.join();
        }
        catch(InterruptedException e){
            System.out.println(e);
        }
        th2.start();
    }
}