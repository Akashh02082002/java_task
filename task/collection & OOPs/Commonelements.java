import java.util.*;

public class Commonelements{
    public static void main(String[] args){
        List<Integer> number = Arrays.asList(10,30,20,40,50,20);
        List<Integer> num = Arrays.asList(30,50,60,70,20);
        List<Integer> common = new ArrayList<>();

        for(Integer n : number){
            if(num.contains(n) && !common.contains(n)){
                common.add(n);
            }
        }
        System.out.println(common);
    }
}