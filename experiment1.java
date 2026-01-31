class Student {

    int uid;
    String name;
    int age;

    // Default constructor
    Student() {
        uid = 0;
        name = "No";
        age = 0;
    }

    // Parameterized constructor
    Student(int id, String studentName, int studentAge) {
        uid = id;
        name = studentName;
        age = studentAge;
    }

    void displayDetails() {
        System.out.println("Student Record");
        System.out.println("ID      : " + uid);
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.println("--------------------");
    }
}

public class experiment1 {
    public static void main(String[] args) {

        Student firstStudent = new Student();
        Student secondStudent = new Student(10261, "Pahul", 19);

        firstStudent.displayDetails();
        secondStudent.displayDetails();
    }
}
//output
//Student Record
//ID      : 0
//Name    : No
//Age     : 0
//--------------------
//Student Record
//ID      : 24bcs13076
//Name    : Ritika
//Age     : 20
//--------------------
