import java.io.IOException;
import java.sql.SQLException;
public class throwsexample4 {
    static void test() throws IOException,SQLException{
 throw new SQLException("no sql error");
    }
    public static void main(String[]args){
        try{
            System.out.println("error");
        test();
        }
        catch(SQLException s){
           System.out.println(s.getMessage());
        }catch(IOException e){
System.out.println(e);

        }
  }
} 
