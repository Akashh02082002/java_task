
import java.util.*;
public class Frequencycounter {
    public static void main(String[] args) {
        List <String> fruit = new ArrayList<>(Arrays.asList("banana","kiwi","apple","banana","orange","apple"));
        List <String> unique = new ArrayList<>();
        int n=fruit.size();
        for(int i=0;i<n;i++){
            if(unique.contains(fruit.get(i))){
                continue;
            }
            // unique.add(fruit.get(i));
            int count=1;
            unique.add(fruit.get(i));
            for(int j=i+1;j<n;j++){
                if(fruit.get(i).equals(fruit.get(j))){
                  count++;
                }
            }
            System.out.println(fruit.get(i)+":"+count);
        }

    }
}