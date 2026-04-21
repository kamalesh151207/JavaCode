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
class C extends B{
    void m3(){
        System.out.print("is fun");
    }
}
class MultiLevelInheritance{
    public static void main(){
        C b=new C();
        b.m1();
        b.m2();
        b.m3();
    }
}
