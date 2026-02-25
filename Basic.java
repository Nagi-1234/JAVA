// class Basic{
//     final int ID;
//     Basic() {
//         ID=1;
//     }
//     public static void main(String[] args) {
//         Basic ob = new Basic();
//         System.out.println(ob.ID);
//     }
// }



class Basic{
    int instanceVar = 10;
    static void myMethod(){
        System.out.println(this.instanceVar);
    }
       public static void main(String[] args) {
        Basic ob = new Basic();
        
    }
}





