class Student
{
    int rollno;
    String name;
    int marks;
}

public class array_of_objects
{
    public static void main(String[] args)
    {
        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "Navin";
        s1.marks = 88;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "harsh";
        s2.marks = 67;

        Student s3 = new Student();
        s3.rollno = 3;
        s3.name = "Kiran";
        s3.marks = 97;


        System.out.println(s1.rollno + " " + s1.name + " " + s1.marks);
        System.out.println(s2.rollno + " " + s2.name + " " + s2.marks);
        System.out.println(s3.rollno + " " + s3.name + " " + s3.marks);

        Student[] students = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (int i = 0; i < students.length; i++) {
            //Student student = students[i];
            System.out.println(students[i].rollno + " " + students[i].name + " " + students[i].marks);
        }
        // enhanced for loop
        for (Student student : students) {
            System.out.println(student.rollno + " " + student.name + " " + student.marks);
        }
    }
}
