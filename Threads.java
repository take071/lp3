public class Threads{
    public static void main(String [] args){
        Thread t = Thread.currentThread();
        System.out.println(t.getName());

     Thread t0 = new Thread(new Meurunnable());
     t0.run();
    }
}