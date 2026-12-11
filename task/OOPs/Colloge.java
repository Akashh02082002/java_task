class University{
    String clgn;
    int clgid;

    public University(int clgid,String clgn) {
        this.clgid = clgid;
        this.clgn = clgn;
    }
    
    void university(){
        System.out.println("Colloge name: "+clgn);
        System.out.println("Colloge id: "+clgid);
    }
}

class Department extends University{
    String deptn;
    String depthod;
    int staff;

    public Department(String deptn, String depthod, int staff, String clgn, int clgid) {
        super( clgid,clgn);
        this.deptn = deptn;
        this.depthod = depthod;
        this.staff = staff;
    }
    void department(){
        super.university();
        System.out.println("Department name: "+deptn);
        System.out.println("Department hod: "+depthod);
        System.err.println("Number of Staff: "+staff);
    }
}

class Student extends Department{
    String name;
    int rollno;
    String sec;

    public Student(String name, int rollno, String sec, String deptn, String depthod, int staff, String clgn, int clgid) {
        super(deptn, depthod, staff, clgn, clgid);
        this.name = name;
        this.rollno = rollno;
        this.sec = sec;
    }
    void student(){
        // super.university();
        super.department();
        System.err.println("Student name: "+name);
        System.err.println("Student roll no: "+rollno);
        System.err.println("Student section is "+sec);
    }
}

public class Colloge {
    public static void main(String[] args) {
        Student s = new Student(
            "Rahul", 34, "A",
            "ECE", "Bala", 12,
            "ABC college", 12006
        );
        s.student();
    }    
}