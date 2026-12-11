
import java.util.*;

public class Setcoll {
    public static void main(String[] args) {
        Map<Integer,String> m = new HashMap<>();
        m.put(101,"Krishna");
        m.put(102,"Akashh");
        m.put(103,"Balaji");

        System.out.println(m);
        Map<Integer,String> n = new HashMap<>();
        n.put(104,"AAkash");
        // n.put(105,"Gokul");

        m.putAll(n);
        System.out.println(m);

        m.putIfAbsent(105,"Murguan");
        System.out.println(m);

        System.out.println(m.get(101));
        System.out.println(m.getOrDefault(501,"Not found"));
        System.out.println(m.containsKey(103));
        System.out.println(m.containsValue("Akashh"));
        // System.out.println(m.getKey());
        m.replace(102,"Ganesh");
        System.out.println(m);
        m.replace(102,"Ganesh","Akashh");
        System.out.println(m);
        m.replaceAll((key,value)-> value.toUpperCase());
        System.out.println(m);

        m.remove(101,"KRISHNA");
        System.out.println(m);

        m.remove(102,"krishna");
        System.out.println(m);
        System.out.println(m.size());

        System.out.println(m.keySet());
        System.out.println(m.values());


    }
}