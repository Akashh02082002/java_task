
import java.util.*;
import java.util.stream.Collectors;

public class Listmethods {

    public static void main(String[] args) {
        List<Integer> number = Arrays.asList(12, 13, 23, 45, 56, 74);
        List<Integer> evennumber = number.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(evennumber);

        int sum = number.stream().reduce(0, (a, b) -> a + b);
        System.out.println(sum);

        System.out.println(Integer.MIN_VALUE);

        int max = number.stream().reduce(0, (a, b) -> a > b ? a : b);
        System.out.println(max);

        int fact = number.stream().reduce(1, (a, b) -> a * b);
        System.out.println(fact);

        List<Integer> numbers = Arrays.asList(12, 13, 12, 45, 56, 74, 13, 45);
        List<Integer> sort = numbers.stream().distinct().sorted().toList();
        System.out.println(sort);

    }
}
