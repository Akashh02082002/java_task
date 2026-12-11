import java.util.*;
import java.util.stream.*;
public class Streamsapi {
    public static void main(String[] args) {
        List <Integer> num = Arrays.asList(52,56,67,63,72,69);
        // for(int n:num){
        //     if(n>65){
        //         System.out.println(n);
        //     }
        // }
        // num.stream().filter(n->n>65).forEach(System.out::println);
        num.parallelStream().forEach(System.out::println);
        Stream.of(137,546,673,773).forEach(System.out::println);

    }
}