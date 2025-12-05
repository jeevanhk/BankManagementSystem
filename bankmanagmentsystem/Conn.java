
package bankmanagmentsystem;
import java.sql.*;


public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{

            c =DriverManager.getConnection("jdbc:mysql://localhost/bankmanagementsystem ","root","manju@2003");
            s=c.createStatement();
        }catch(Exception e){
            System.out.println(e);
        }
    
}
}
