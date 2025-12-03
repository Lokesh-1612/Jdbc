package com.Lokesh.mysqldbcon;

import java.sql.Connection;
import java.sql.DriverManager;
public class DbCon {
    public static Connection getDbCon(){
        Connection dbCon=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            dbCon = DriverManager.getConnection("jdbc:mysql://localhost:3306/lokesh", "root", "Loki@1612");
            System.out.println("connected");
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return dbCon;
    }
}
