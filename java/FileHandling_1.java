// import java.io.Bufferreader;
import java.io.*;
import java.lang.*;
public class FileHandling_1{
    public static void main(String [] args){
        // try{
        //     FileWriter writer = new FileWriter("student.txt",true);
        //     writer.write("\nI am krishna");

        //     writer.close();
        //     System.out.println("written successfully");

        // }
        // catch(IOException e){
        //     System.out.println(e);
        // }
        try{
            BufferedReader reader = new BufferedReader(new FileReader("student.txt"));
            String letter;
            // System.out.println((char)reader.read());
            // System.out.println((char)reader.read());
            // System.out.println((char)reader.read());
            // System.out.println((char)reader.read());
            while((letter=reader.readLine())!=null){
                System.out.println(letter);
            }
        }
        catch(IOException e){
            System.out.println(e);
        }
        // try{
        //     FileWriter writer = new FileWriter("student.txt",true);
        //     writer.write("Krishna is singer ");
        //     writer.write("Krishna is developer");
        //     writer.close();
        //     System.out.println("written succesfully");
        // }
        // catch(IOException e){
        //     System.out.println(e);
        // }
        // try{
        //     File txt= new File("student.txt");
        // if(txt.createNewFile()){
        //     System.out.println("file created succesfully");
        // }
        // else{
        //     System.out.println("already exists");
        // }
        // }
        // catch(IOException e){
        //     System.out.println(e);
        // } name age email contact write store update delete read
    }
}