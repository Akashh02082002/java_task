import java.util.*;
// import java.util.stream;
public class Streamsfunction{
    public static void main(String[] args){
        List<Integer> num = Arrays.asList(10,30,25,40,55,30,55,10,35,25);
        // num.stream().map(n->n*2).forEach(System.out::println);
        // num.stream().distinct().forEach(System.out::println);
        // num.stream().sorted().forEach(System.out::println);
        // num.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        // num.stream().limit(3).forEach(System.out::println);
        // num.stream().skip(3).forEach(System.out::println);
        // num.stream().peek(n->System.out.println("Before "+":"+n)).map(n->n*2).forEach(n-> System.out.println(n));
        // num.stream().filter(n->n>20).forEach(System.out::println);
        // num.stream().takeWhile(30).forEach(System.out::println);

        num.stream().peek(n->System.out.println("Before "+n)).map(n->n*2).filter(n->n>100).forEach(System.out::println);

    }
}