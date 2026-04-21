class A{
    final int x=10;
}
class B extends A{
    int x=20;
    void m1(){
        System.out.println(x);
        System.out.println(super.x);
    }
}
public class Final {
    public static void main(){
        B b1=new B();
        b1.m1();
    }
}
