package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {
    public static Connection getConnection(){
        Connection con = null;
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/students_db","root","");
            if (con!=null){
                System.out.println("Database Connected Successfully");
            }
        }
        catch (Exception e){
            System.out.println("Database cannot be connected"+e.getMessage());

        }
        return con;
    }
}
