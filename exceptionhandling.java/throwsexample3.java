public class throwsexample3 {
    String a="";
    static void readfile() throws NullPointerException{
        throw new NullPointerException("not");  }
    public static void main(String[]args){
        try{
            throw new NullPointerException("not found");
 }catch(NullPointerException n){ //n=new NullPointerException("not found")
    System.out.println(n.getMessage());
    try{
        readfile();
    }catch(NullPointerException e){
        System.out.println(e.getMessage());
    } 
    System.out.println("program ends");
        } 
}  }
