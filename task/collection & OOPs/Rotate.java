import java.util.*;

public class Rotate{
    public static void main(String [] args){
        List<Integer> number = Arrays.asList(1,2,3,4,5);
        ArrayList<Integer> num = new ArrayList<>();
        int k=3;
        int n=number.size();
        int k1=n-k;
        for(int i=k1;i<n;i++){
            num.add(number.get(i));
        }
        for(int i=0;i<k1;i++){
            num.add(number.get(i));
        }
        System.out.println(num);
    }
}