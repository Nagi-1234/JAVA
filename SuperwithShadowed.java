class Parent{
    String name = "Parent";
}
class Child extends Parent{
    String name = "Child";
    void display() {
        System.out.println(name);
        System.out.println(this.name);
        System.out.println(super.name);
    }
}


public class SuperwithShadowed {
    public static void main(String[] args) {
        Child ob = new Child ();
        ob.display();
    }
    
}
