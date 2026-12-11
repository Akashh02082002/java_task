class Doctor extends Clinic{
    int salary;

    public Doctor( String name, String desgination, String department,int salary) {
        super(name, desgination, department);
        this.salary = salary;
    }
    void Doctor(){
        super.clinic();
        System.err.println("The salary is "+ salary);
    }
}
class Nurse extends Clinic{
    int salaries;

    public Nurse(String name, String desgination, String department,int salaries) {
        super(name, desgination, department);
        this.salaries = salaries;
    }
    void nurse(){
        super.clinic();
        System.err.println("The salary is "+ salaries);
    }
}
class Clinic {
    String name;
    String desgination;
    String department;

    public Clinic(String name, String desgination, String department) {
        this.name = name;
        this.desgination = desgination;
        this.department = department;
    }
    void clinic(){
        System.err.println("The name is "+name+" and desgination "+desgination+" and also department name is "+department);
    }

}
public class Hospital {
    public static void main(String[] args) {
        Doctor d = new Doctor("Akashh","Doctor","Neurology",90000);
        d.Doctor();
        // System.out.println();
        Nurse n = new Nurse("Arun","Nurse","Ward001",30000);
        n.nurse();
        System.err.println();
        
    }
}