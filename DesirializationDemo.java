import java.io.*;

// Step 1: Serializable class
class Student implements Serializable {
    int id;
    String name;

    // Constructor
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class DesirializationDemo {
    public static void main(String[] args) {

        // =========================
        // SERIALIZATION (Object → File)
        // =========================
        try {
            Student s1 = new Student(101, "Azad");

            FileOutputStream fos = new FileOutputStream("student.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(s1);

            oos.close();
            fos.close();

            System.out.println("Serialization Done ✅");

        } catch (Exception e) {
            System.out.println(e);
        }

        // =========================
        // DESERIALIZATION (File → Object)
        // =========================
        try {
            FileInputStream fis = new FileInputStream("student.txt");
            ObjectInputStream ois = new ObjectInputStream(fis);

            Student s2 = (Student) ois.readObject();

            ois.close();
            fis.close();

            System.out.println("Deserialization Done ✅");
            System.out.println("ID: " + s2.id);
            System.out.println("Name: " + s2.name);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}