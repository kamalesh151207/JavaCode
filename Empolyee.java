import java.util.*;
class Empolyee {
    String name;
    String designation;
    int salary;
    Empolyee(String n, String d, int s) {
        name = n;
        designation = d;
        salary = s;
}
void display() {
    System.out.println("Name: " + name);
    System.out.println("Designation: " + designation);
    System.out.println("Salary: " + salary);
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter salary: ");
        int s = sc.nextInt();
        System.out.print("Enter name: ");
        String n = sc.nextLine();
        System.out.print("Enter designation: ");
        String d = sc.nextLine();
        Empolyee a=new Empolyee(n,d,s);
        a.display();
    }
}
