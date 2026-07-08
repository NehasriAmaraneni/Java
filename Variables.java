class Student{
    String name = "Neha";
    int age = 18;
    double CGPA = 9.8;
}
public class Variables{
public static void main(String[]args){
    Student s1 = new Student();
    System.out.println("Student name:" + s1.name);
     System.out.println("Student age:" + s1.age);
      System.out.println("Student CGPA:" + s1.CGPA);
}
}
