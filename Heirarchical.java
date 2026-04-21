class A {
    void m1(){
        System.out.print("Java ");
    }
}
class B extends A{
    void m2(){
        System.out.print("Program ");
    }
}
class C extends A{
    void m3(){
        System.out.print("is fun");
    }
}
public class Heirarchical{
    public static void main(){
        C b2=new C();
        B b1=new B();
        b1.m1();
        b1.m2();
        b2.m3();
    }
}