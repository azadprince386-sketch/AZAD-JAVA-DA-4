import java.io.*;

public class SerializationDeserializationDemo {

    public static void main(String[] args) {

        // Create object
        Student s1 = new Student(101, "Azad");

        // ================= SERIALIZATION =================
        try {
            FileOutputStream fos = new FileOutputStream("student.ser");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(s1);
            oos.close();
            fos.close();

            System.out.println("Object serialized successfully");

        } catch (IOException e) {
            System.out.println("Serialization Error: " + e);
        }

        // ================= DESERIALIZATION =================
        try {
            FileInputStream fis = new FileInputStream("student.ser");
            ObjectInputStream ois = new ObjectInputStream(fis);

            Student s2 = (Student) ois.readObject();
            ois.close();
            fis.close();

            System.out.println("Student data:");
            System.out.println("ID: " + s2.id);
            System.out.println("Name: " + s2.name);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization Error: " + e);
        }
    }
}