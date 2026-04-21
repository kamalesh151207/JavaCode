class A{
    void m1(int a,float b){
        System.out.println(15);
    }
    void m1(float a,int b){
        System.out.println(20);
    }
}
class Overloading{
    public static void main(String[] args){
        A a = new A();
        a.m1(10, 20.5f);
        a.m1(20.5f, 10);
    }
}
