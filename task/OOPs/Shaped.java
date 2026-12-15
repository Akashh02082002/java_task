class Shapess{
    public void area(){
        System.out.println("calculate the area");
    }
}

class Circle extends Shapess{
    public void area(double radius){
        System.out.println("Area of circle: "+ (2*3.14*radius));
    }
}

class Triangle extends Shapess{
    public void area(double height,double base){
        System.out.println("area of triangle: "+((1/2)*height*base));
    }
}

public class Shaped{
    public static void main(String [] args){
        Circle c = new Circle();
        c.area(24.50);

        Triangle t = new Triangle();
        t.area(14.50,10.50);
    }
}