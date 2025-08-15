public class Demo{
    public static void main(String[] args) {
        World w=new World();
        w.start();
        for(;;){
            System.out.println(Thread.currentThread().getName());
        }
    }
    
}

class World extends Thread{
   public  void run(){
    for(;;){
        System.out.println("Run");

    }

   }
}