class Laptop{
    private Laptop(){


    }
}

public class StaticFactoryMethod extends Laptop{
    public static void main(String[] args) {
        Basic ob = new Basic();
        Laptop obj = new Laptop();
        //cant create class 
    }
    
}
