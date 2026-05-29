import java.io.*;

// Simple serializable class
class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int age;
    private transient String secret; // not serialized
    private static String species = "Homo sapiens"; // static not serialized

    public Person(String name, int age, String secret) {
        this.name = name;
        this.age = age;
        this.secret = secret;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + ", secret='" + secret + "', species='" + species + "'}";
    }
}

public class SerializationDemo {

    public static void main(String[] args) {
        Person p = new Person("Aman", 21, "my-secret");
        String file = "person.obj";

        // Serialize
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(p);
            oos.flush();
            System.out.println("Serialized Person to " + file);
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }

        // Reset secret and species to show non-serialized behavior
        // (note: species is static and not serialized)

        // Deserialize
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof Person) {
                Person p2 = (Person) obj;
                System.out.println("Deserialized: " + p2);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }

        System.out.println("Demo complete: person.obj");
    }
}
