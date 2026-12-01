
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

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

class SortingHelper implements Comparator<Student> {

    @Override

    public int compare(Student obj1, Student obj2) {

        return obj1.roll - obj2.roll;

        //return obj2.roll - obj1.roll ;
    }

}

public class ComparatorExample {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Amith", 80.5);

        Student s2 = new Student(13, "Rohit", 70.5);

        Student s3 = new Student(12, "Mohit", 60.5);

        ArrayList al = new ArrayList();

        al.add(s1);

        al.add(s2);

        al.add(s3);

        System.out.println(al);

        SortingHelper sh = new SortingHelper();

        Collections.sort(al, sh);

        System.out.println(al);
    }
}
