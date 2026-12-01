
import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {

    int roll;
    String name;
    double marks;

    public Student(double marks, String name, int roll) {
        this.marks = marks;
        this.name = name;
        this.roll = roll;
    }

    @Override
    public int compareTo(Student obj) {
        return this.roll - obj.roll;

        //if it return positive value then it will sort it in ascending if negative then nothing if zero then nothing
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student{");
        sb.append("roll=").append(roll);
        sb.append(", name=").append(name);
        sb.append(", marks=").append(marks);
        sb.append('}');
        return sb.toString();
    }

}

public class ComparableExample {

    public static void main(String[] args) {
        Student s1 = new Student(80.5, "Aman", 11);
        Student s2 = new Student(85.2, "Kallu", 14);
        Student s3 = new Student(90.3, "Raju", 12);

        ArrayList<Student> list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        Collections.sort(list);

        System.out.println(list);

        //compararble is used for natural sorting of customizable objects using compareTo method
    }
}
