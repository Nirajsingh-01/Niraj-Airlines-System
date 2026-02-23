
package airlinemanagementsystem;

import java.sql.*;

public class conn {
    
    Connection c;
    Statement s;
    
    public conn(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c=DriverManager.getConnection("jdbc:mysql:///airlinemanagementsystem","root","Niraj@123");
            s=c.createStatement();
            
        } catch(Exception e){
            e.printStackTrace();
        }
        
    
 }
}