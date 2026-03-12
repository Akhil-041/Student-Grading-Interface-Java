import java.util.*;
class Subject {

    String code;
    String name;
    int marks;
    String grade;

    Subject(String code, String name, int marks, String grade) {
        this.code = code;
        this.name = name;
        this.marks = marks;
        this.grade = grade;
    }
}

class Student {

    String roll;
    String name;
    String password;
    ArrayList<Subject> subjects;

    Student(String roll, String name, String password) {
        this.roll = roll;
        this.name = name;
        this.password = password;
        subjects = new ArrayList<>();
    }
}

public class StudentResultPortal {

    static HashMap<String, Student> students = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadData();

        System.out.println("===== Student Result Portal =====");

        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if(students.containsKey(roll) && students.get(roll).password.equals(pass)) {
            showDashboard(students.get(roll));
        }
        else {
            System.out.println("Invalid Credentials");
        }
    }

    static void loadData() {

        Student s1 = new Student("STU2024001","Roronoa Zoro","zoro");
        s1.subjects.add(new Subject("CS101","Data Structures",92,"A"));
        s1.subjects.add(new Subject("CS102","Operating Systems",88,"A"));
        s1.subjects.add(new Subject("CS103","Database",85,"B"));
        s1.subjects.add(new Subject("CS104","Networks",90,"A"));

        Student s2 = new Student("STU2024002","Monkey D. Luffy","luffy");
        s2.subjects.add(new Subject("CS101","Data Structures",75,"B"));
        s2.subjects.add(new Subject("CS102","Operating Systems",68,"C"));
        s2.subjects.add(new Subject("CS103","Database",72,"B"));
        s2.subjects.add(new Subject("CS104","Networks",65,"C"));

        Student s3 = new Student("STU2024003","Vinsmoke Sanji","sanji");
        s3.subjects.add(new Subject("CS101","Data Structures",88,"A"));
        s3.subjects.add(new Subject("CS102","Operating Systems",82,"B"));
        s3.subjects.add(new Subject("CS103","Database",90,"A"));
        s3.subjects.add(new Subject("CS104","Networks",85,"B"));

        students.put(s1.roll, s1);
        students.put(s2.roll, s2);
        students.put(s3.roll, s3);
    }

    static void showDashboard(Student s) {

        System.out.println("\n===== Student Dashboard =====");

        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.roll);
        System.out.println("Semester: Fall 2024");

        System.out.println("\nSubject Results");
        System.out.println("----------------------------------------------");
        System.out.printf("%-10s %-20s %-8s %-8s %-8s\n",
                "Code","Subject","Marks","Grade","Status");

        int total = 0;

        for(Subject sub : s.subjects) {

            total += sub.marks;

            String status = sub.marks >= 40 ? "Pass" : "Fail";

            System.out.printf("%-10s %-20s %-8d %-8s %-8s\n",
                    sub.code, sub.name, sub.marks, sub.grade, status);
        }

        double avg = (double) total / s.subjects.size();

        System.out.println("\nOverview");
        System.out.println("Total Subjects: " + s.subjects.size());
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + String.format("%.1f", avg) + "%");

    }
}
