package BankManagement;

import java.sql.*;


// 1.Register Connection
// 2.Create Connection
// 3.Create Statement
// 4.Execute Query
// 5.Close Connection

public class Conn {

    Connection c;
    Statement s;
   public Conn(){
    try {
        //1.
    //loads class by its name   class name of the mysql connector  
      Class.forName("com.mysql.cj.jdbc.Driver"); 
      //2.
    //to establish a connection to a database
    //c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "Bhumiroot@123");
    c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem", "root", "Bhumiroot@123");

      //3.
    // Creating Statement
    s = c.createStatement();
    } catch (Exception e) {
      System.out.println(e);
    }
   }
}
