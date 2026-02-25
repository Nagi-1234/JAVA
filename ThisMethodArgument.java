
class Service{
    static void process(Task t){
        System.out.println(t);

    }
}
class Task{
    static Task o = new Task();
    static void start() {
        Service.process(o);
    }
}
public class ThisMethodArgument {
    public static void main(String[] args) {
        Task.start();
    }
    
}
