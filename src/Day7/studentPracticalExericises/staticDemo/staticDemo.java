package Day7.studentPracticalExericises.staticDemo;

public class staticDemo {


    static class Student{
        static String collegeName = "scoe";
        String name;

        Student(String name){
            this.name = name;

        }
    }

    public static void main(String[] args){
        Student s1 = new Student("Arshad");
        Student s2 = new Student("Aniket");

        System.out.println(s1.name);
        System.out.println(s1.collegeName);
        System.out.println(s2.collegeName);
        System.out.println(Student.collegeName);

        s1.collegeName = "abc";

        System.out.println(s1.collegeName);
        System.out.println(s2.collegeName);
        System.out.println(Student.collegeName);


    }
}
