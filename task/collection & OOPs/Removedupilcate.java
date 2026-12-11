import java.util.*;

public class Removedupilcate {
    public static void main(String[] args) {
        ArrayList <Integer> numbers = new ArrayList<>(Arrays.asList(4,2,7,2,4,9));
        ArrayList <Integer> uni = new ArrayList<>();
        // numbers.add(120);
        // numbers.add(110);
        // numbers.add(130);
        // numbers.add(120);
        // numbers.add(160);
        // numbers.add(140);
        // numbers.add(130);
        // System.out.println(numbers);
        
       for(Integer num:numbers){
        if(!uni.contains(num)){
            uni.add(num);
        }
       }
       System.out.println(uni);
    }
}
// map is a interface used to store data in key value pairs