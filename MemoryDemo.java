 class Student {
    int rollNo;
    String name;
    double marks;

    // Constructor
    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Display student details
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("-------------------");
    }
}

class MemoryDemo {
    public static void main(String[] args) {

        System.out.println("Java Stack and Heap Memory Demo");
        System.out.println("===============================");

        // Creating three objects in heap memory
        Student s1 = new Student(101, "John", 85.5);
        Student s2 = new Student(102, "Bob", 90.0);
        Student s3 = new Student(103, "Charlie", 78.5);

        // Stack stores the object references
        System.out.println("\nStack References:");
        System.out.println("s1 -> Student Object 1");
        System.out.println("s2 -> Student Object 2");
        System.out.println("s3 -> Student Object 3");

        // Displaying heap object data
        System.out.println("\nHeap Objects:\n");

        s1.display();
        s2.display();
        s3.display();

        // Demonstrating multiple references to one object
        Student s4 = s1;

        System.out.println("s4 also refers to s1 object.");
        System.out.println("s1 == s4: " + (s1 == s4));

        // Memory explanation
        System.out.println("\nMemory Explanation:");
        System.out.println("Stack: s1, s2, s3 and s4 references");
        System.out.println("Heap: Three Student objects");
        System.out.println("s1 and s4 point to the same object.");

        // Removing references
        s1 = null;
        s2 = null;
        s3 = null;
        s4 = null;

        System.out.println("\nAll Student references are set to null.");
        System.out.println("Objects are now eligible for garbage collection.");
    }
}
