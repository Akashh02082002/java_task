import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.*;
import java.util.Scanner;

class Filehandling {
    // Static Scanner se = new Scanner(System.in);
    String filen;
    String name;
    String mail;
    int age;
    int phoneno;

    public Filehandling(String name, String mail, int age, int phoneno) {
        // this.filen=filen;
        this.name = name;
        this.mail = mail;
        this.age = age;
        this.phoneno = phoneno;
    }

    void newfile() {
        try {
            File f = new File("Details.txt");
            if (f.createNewFile()) {
                System.out.println("File is creatd");
            } else {
                System.out.println("Already extis");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    void update() {
        try {
            FileWriter writer = new FileWriter("Details.txt", true);
            writer.write("Name: " + name);
            writer.write("\n mail: " + mail);
            writer.write("\n age: " + age);
            writer.write("\n Phone no: " + phoneno);
            writer.write("\n\n");
           
            writer.close();
            System.out.println("Details is added ");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    void read(){
        try {
            BufferedReader reader = new BufferedReader(new FileReader("Details.txt"));
            String letter;
            while((letter=reader.readLine())!=null){
                System.out.println(letter);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    void delete(){
        try {
            FileWriter writer = new FileWriter("student.txt");
            writer.write(" ");
            writer.close();
            System.out.println("deleted succesfully");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

public class Filehandlingtask1 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Filehandling file = new Filehandling("akas","akashh@gmail.com",24,123456780);
        int choices;
        // next();
        do{

            System.out.println("1.Create a new file");
            System.out.println("2.Update the file");
            System.out.println("3.Read the file");
            System.out.println("4.Delete the file");

            System.out.print("Enter the choices: ");
            choices = sc.nextInt();
            
            switch (choices) {
                case 1:
                    file.newfile();
                    break;
                case 2:
                     file.update();
                     break;
                case 3:
                     file.read();
                     break;
                case 4:
                    file.delete();
                    break;
                default:
                    System.out.println("Thanks for visiting! ");
                    // throw new AssertionError();5
                    break;
            }
        }while(choices!=5);

    }
}
