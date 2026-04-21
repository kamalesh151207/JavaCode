class Parent {
    void display() {
        System.out.println("Parent class method");
    }
}
class Overriding extends Parent {
    void display() {
        System.out.println("Overridden method in Child class");
    }

    public static void main(String[] args) {
        Overriding obj = new Overriding();
        obj.display();
    }
}
