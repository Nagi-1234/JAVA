class Basic{
    private static Basic instance;
    public static Basic getInstance() {
        if(instance==null)
            instance = new Basic();
        return instance;

    }
    private Basic(){

    }

}




public class SingleTonPatternUsingStatic {
    public static void main(String[] args) {
        Basic s1 = Basic.getInstance();
        System.out.println(s1);
        Basic s2 = Basic.getInstance();
        System.out.println(s2);
        System.out.println(s1==s2);
    }
    
}
