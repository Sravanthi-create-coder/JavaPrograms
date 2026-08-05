import java.io.IOException;
public class throwsexample {
    static void display() throws IOException{
throw new IOException("file not found");
    } 
    public static void main(String[]args){
try{
    display();
}catch(IOException e){
    System.out.println(e.getMessage());
}
    }
    
}
