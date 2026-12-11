public class Lambda{
    public static void main(String[] args){
        Normal n1 = (a)->{
            if(a>=18){
              System.out.println("Can vote");
            }
            else{
              System.out.println("Can't be vote");
            }
        };	
        n1.display(30);
    }
}

interface Normal {
    void display(int y);
}