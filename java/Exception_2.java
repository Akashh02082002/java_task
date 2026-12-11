import java.util.*;
import java.lang.Exception;

class DivideByZero extends Exception{
    public DivideByZero(String msg){
        super(msg);
    }
}
public class Exception_2  {

    public static void main(String[] args) throws DivideByZero{
        try {
            int a = 5;
            int b = a / 0;
            throw new DivideByZero("/ by zero");
        } catch (Exception e) {
            
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("exception is finished");
        }
    }
}
