package Practice;

public class Main {
    public static void main(String[] args) {
        /**
         * This is the main method.
         */
        Student rojj = new Student();
        Student random = new Student(rojj);
        System.out.println("Rojj's Roll Number: " + rojj.rno + ", Name: " + rojj.name + ", Marks: " + rojj.marks);
        System.out.println("Random's Roll Number: " + random.rno + ", Name: " + random.name + ", Marks: " + random.marks);
    }
}

class Student {
    int rno;
    String name;
    float marks;

    Student() {
        this.rno = 40;
        this.name = "Subhankar";
        this.marks = 94.9f;
    }

    Student(Student other) {
        this.rno = other.rno;
        this.name = other.name;
        this.marks = other.marks;
    }
}
