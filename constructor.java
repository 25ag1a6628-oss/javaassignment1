// Java program to demonstrate a constructor

class Student {
    String name;
    int age;

    // Constructor
    Student(String n, int a) {
        name = n;
        age = a;
    }

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        // Creating object using constructor
        Student s1 = new Student("Alice", 20);

        // Displaying object details
        s1.display();
    }
}
