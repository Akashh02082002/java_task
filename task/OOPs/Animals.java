class Animal{
    public void sound(){
        System.out.println("How does animal sound make");
    }
}

class Dog extends Animal{
    public void sound(){
        System.out.println("dog is barking");
    }
}

class Cat extends Animal{
    public void sound(){
        System.out.println("cat is meow");
    }
}

class Cow extends Animal{
    public void sound(){
        System.out.println("cow is boww");
    }
}

public class Animals {
    public static void main(String[] args) {
        Dog a = new Dog();
        a.sound();
        Cow c = new Cow();
        c.sound();
        Cat ca = new Cat();
        ca.sound();
    }
}