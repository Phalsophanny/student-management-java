package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static String URL = "jdbc:mysql://localHost:3306/stu_storeDetail";
    public static String USER = "root";
    public static String PASS = "Mysql@123";

    public static Connection connectToDatabase(){
        try{
            return DriverManager.getConnection(URL,USER,PASS);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

}
