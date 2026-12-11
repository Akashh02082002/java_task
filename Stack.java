
import java.util.HashSet;

class Stack{
    public static void main(String[] args) {
        // Deque <Integer> num = new LinkedList<>();
        // num.push(10);
        // num.push(20);
        // num.add(30);
        // num.add(10);
        // System.out.println(num);
        // int n = num.search(20);
        // System.out.println(n);
        HashSet<Integer> number=new HashSet<> ();
        number.add(123);
        number.add(100);
        number.add(125);
        System.out.println(number);
        HashSet<Integer> num=new HashSet<> ();
        num.add(190);
        num.add(185);
        number.addAll(num);
        System.out.println(number);
       System.out.println("remove"+ number.remove(190));
       System.out.println("remove all: "+number.removeAll(num));
       System.out.println(number);
       System.out.println(number.contains(100));
       number.add(190);
       number.add(185);
       System.out.println(number.containsAll(num));
       System.out.println("Size: "+number.size());
       System.out.println("empty: "+ number.isEmpty());
       Integer [] arr=number.toArray(new Integer[0]);
    //    System.out.println(arr.toString());
    for(int a:arr){
        System.out.println(a);
    }
    number.clear();
    System.out.println("empty: "+number.isEmpty());

    }
}