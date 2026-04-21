class A{
    void m1(){
        System.out.print("Java ");
    }
}
class B extends A{
    void m1(){
        System.out.print("Program ");
        super.m1();
    }
}
class Super{
    public static void main(){
        B b1=new B();
        b1.m1();
    }
}