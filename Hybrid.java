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
        System.out.print("is ");
    }
}
class D extends B{
    void m4(){
        System.out.print("fun");
    }
}
public class Hybrid{
    public static void main(){
        C b2=new C();
        D b1=new D();
        b1.m1();
        b1.m2();
        b2.m3();
        b1.m4();
    }
}