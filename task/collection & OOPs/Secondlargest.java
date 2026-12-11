import java.util.*;
public class Secondlargest{
    public static void main(String[] args){
        List<Integer> number = Arrays.asList(23,10,45,30,24,28,45);
        int max=0;
        int smax=0;
        for(int i=0;i<number.size();i++){
            if(number.get(i)>max){
                max=number.get(i).intValue();
            }
            else if(number.get(i)>smax && max!=smax && max!=number.get(i)){
                smax=number.get(i).intValue();
            }
        }

        System.out.println(smax);
    }
}