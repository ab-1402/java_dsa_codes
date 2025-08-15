public class Priority {
    public static void main(String[] args) {
        Text t1=new Text("ABHAY1");
        Text t2=new Text("ABHAY2");
        Text t3=new Text("ABHAY3");
        t1.setPriority(Thread.NORM_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
        
    }
    
}

class Text extends Thread{
    public Text(String name){
        super.setName(name);
    }

    public void run(){

    for(int i=6;i>0;i--){
        

        System.out.println(Thread.currentThread().getName()+" = " +i);

    }
}


}
