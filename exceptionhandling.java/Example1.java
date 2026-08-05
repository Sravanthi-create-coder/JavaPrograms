public class Example1 {
    public static void main(String[] args){
       try{
         int a=10;
        int b=0;
        int c=10/0;
       }
       catch(ArithmeticException e){
        System.out.println("can't divide by zero");
    System.out.println(e);//error,ex
    System.out.println(e.getMessage());   
    }
       finally{
        System.out.println("program end");
       }

    }
    
}
