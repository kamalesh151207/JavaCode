import java.util.*;
 class Student{
    String name;
    int age;
    Student(String X, int Y){ 
        X=name;
        Y=age;
        System.out.println("Name: " + X);
        System.out.println("Age: " + Y);
    }
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    Student s1=new Student();
    System.out.println("Enter name:");
    s1.name=sc.nextLine();
    System.out.println("Enter age:");
    s1.age=sc.nextInt();
    Student s2=new Student();
    s2.display(s1.name, s1.age);
}



