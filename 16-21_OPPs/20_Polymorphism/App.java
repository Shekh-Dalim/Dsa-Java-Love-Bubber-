
// 1. Compile-time Polymorphism (Method Overloading)
// public class App {

//     // Compile-time Polymorphism
//     // Method Overloading
//     // Same method name but different parameters

//     public void add(int a, int b) {
//         System.out.println(a + b);
//     }

//     public void add(int a, int b, int c) {
//         System.out.println(a + b + c);
//     }

//     public static void main(String[] args) {

//         App obj = new App();

//         obj.add(10, 20);
//         obj.add(10, 20, 30);
//     }
// }



// 2. Runtime Polymorphism (Method Overriding)
// Parent Class
class Animal {

    public void sound() {
        System.out.println("Animal makes sound");
    }
}

// Child Class
class Dog extends Animal {

    // Runtime Polymorphism
    // Method Overriding
    // Same method name and same parameters

    @Override
    public void sound() {
        System.out.println("Dog is barking");
    }
}

public class App {
    public static void main(String[] args) {

        // Parent reference and child object
        Animal obj = new Dog();

        obj.sound();
    }
}