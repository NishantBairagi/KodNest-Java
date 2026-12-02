
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

class Student {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {

        this.roll = roll;

        this.name = name;

        this.marks = marks;

    }

    @Override

    public String toString() {

        return roll + " " + name + " " + marks;

    }

}

public class HashMapEx {

    public static void main(String[] args) {

        Student s1 = new Student(11, "Amith", 80.5);

        Student s2 = new Student(13, "Rohit", 70.5);

        Student s3 = new Student(12, "Mohit", 60.5);

        HashMap<Integer, Student> map = new HashMap<>();

        map.put(1, s1);
        map.put(2, s2);
        map.put(3, s3);

        System.out.println(map);

        System.out.println("Keys");
        Set keys = map.keySet();
        Iterator itr = keys.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());

        }
        System.out.println("Values");
        Collection values = map.values();
        Iterator itr2 = values.iterator();
        while (itr2.hasNext()) {
            System.out.println(itr2.next());

        }

        System.out.println("Entry");
        Set<Entry<Integer, Student>> entry = map.entrySet();
        Iterator itr3 = entry.iterator();
        while (itr3.hasNext()) {
            System.out.println(itr3.next());

        }

    }
}
