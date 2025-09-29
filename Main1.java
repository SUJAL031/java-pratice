// File: Main.java
import java.io.*;

// Student class must implement Serializable to allow serialization
class Student implements Serializable {
    private static final long serialVersionUID = 1L; // version control

    private int id;
    private String name;
    private double marks;

    // Constructor
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // To display Student details
    @Override
    public String toString() {
        return "Student { " +
                "ID = " + id +
                ", Name = '" + name + '\'' +
                ", Marks = " + marks +
                " }";
    }
}

public class Main1 {
    public static void main(String[] args) {
        String filename = "student.ser";

        // Create a Student object
        Student student1 = new Student(101, "Bharat", 89.5);

        // ---------------- Serialization ----------------
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(student1);
            System.out.println("Student object has been serialized and saved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // ---------------- Deserialization ----------------
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Student student2 = (Student) ois.readObject();
            System.out.println("Student object has been deserialized:");
            System.out.println(student2);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
