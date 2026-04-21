import java.io.*;
interface in1 {
    void display();
    int a=10;
} 
class TestClass implements in1{
public void display(){
    System.out.println("Hello");
}
public static void main(String[] args){
    TestClass t=new TestClass();
    t.display();
    System.out.println(a);
}
}
