public class Example2 {
    public static void main(String[] args){
       try{ int a=0/0;
        String b="Sravs";
        
        
       } catch(Exception error){
        System.out.println(error);
       }
       finally{
        System.out.println("program end");
       }
    }
    
}
