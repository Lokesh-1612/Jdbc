package com.Lokesh.jdbcapps;

import com.Lokesh.mysqldbcon.DbCon;

import java.sql.*;

public class App1 {
    public static int createEmployeeTable(){
        int res =0;
        try {
            Connection dbCon = DbCon.getDbCon();
            Statement myStatement = dbCon.createStatement();
            String myQuery = "create table student(empid int primary key,empName varchar(15) not null,salary int not null)";
            res = myStatement.executeUpdate(myQuery);
            dbCon.close();
            myStatement.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }
    public static int saveEmployeeRecord( Student student1 ){
        int temp =0;
        try{
            Connection dbCon = DbCon.getDbCon();
            PreparedStatement myStatement = dbCon.prepareStatement("insert into student values(?,?,?)");
            myStatement.setInt(1,student1.getEmpid());
            myStatement.setString(2, student1.getEmpNme());
            myStatement.setInt(3,student1.getSalary());
            temp = myStatement.executeUpdate();
            dbCon.close();
            myStatement.close();
        } catch (Exception e) {  e.printStackTrace();}
        return  temp;
    }
    public static int updateEmployeeRecord(){
        int res=0;
        try{
            Connection dbCon = DbCon.getDbCon();
             Statement myStatement = dbCon.createStatement();
            String myQuery ="update student set salary=45000 where empid =601 ";
            res = myStatement.executeUpdate(myQuery);
            dbCon.close();
            myStatement.close();

        } catch (Exception e) {  e.printStackTrace();}
        return  res;
    }
    public static void main(String[] args) {
     //System.out.println(App1.createEmployeeTable()==0?"Table is created":"Error While Creating Table");
        Student student1 =new Student("bharath",15000,605);
        int insertQueryResult =App1.saveEmployeeRecord(student1);
     System.out.println(insertQueryResult==1?insertQueryResult+"Record is Saved":"Error while Saving Record");
     //int updateQueryResult = App1.updateEmployeeRecord();
        // System.out.println(updateQueryResult==1?updateQueryResult+"Record is updated":"error While Updating Record");

    }
}

