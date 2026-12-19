// Parent Class
class Animal {

    public void eat() {
        System.out.println("Animal is eating");
    }
}

// Child Class
class Dog extends Animal {

    public void bark() {
        System.out.println("Dog is barking");
    }
}

public class App {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.eat();  // Parent class method
        d.bark(); // Child class method
    }
}