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
class SingleInheritance{
    public static void main(){
        C b=new C();
        b.m1();
        b.m2();
    }
}
