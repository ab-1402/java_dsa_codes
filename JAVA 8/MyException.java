public class MyException extends RuntimeException{

    public MyException(String message){
        super(message);
    }
}

class Main{
    public static void main(String[] args) {
        Main m=new Main();
        try{
            m.validUser(76);
            return;
            
        }catch(MyException me){
            System.out.println(me.getMessage());

        }finally{
            System.out.println("Tuzya nanachi tang");
        }
        
    }


    public void validUser(int age){
        if(age<18){
            throw new MyException("Age is less than 18");
        }
        System.out.println("USer Registation Successfull");
    }
}


