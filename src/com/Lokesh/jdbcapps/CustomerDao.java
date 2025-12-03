package com.Lokesh.jdbcapps;

import com.Lokesh.mysqldbcon.DbCon;

import java.sql.*;
import java.util.ArrayList;
import java.util.EmptyStackException;

public class CustomerDao {
    static Connection dbCon =null;
    public static int createCustomerTable()  {
        int res=0;
        try {
            Connection dbCon = DbCon.getDbCon();
            Statement myStatement = dbCon.createStatement();
            String myQuery = "create table Customer(id int primary key,pswrd varchar(10) unique,name varchar(10) not null,phone bigint unique,city varchar(10) not null)";
            res = myStatement.executeUpdate(myQuery);
            dbCon.close();
            myStatement.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;

    }
    public static int saveCustomerRecord(Customer customer1){
        int res =0;
        try{
            Connection dbCon = DbCon.getDbCon();
            PreparedStatement myStatement = dbCon.prepareStatement("insert into Customer values(?,?,?,?,?)");
            myStatement.setInt(1,customer1.getId());
            myStatement.setString(2, customer1.getPswrd());
            myStatement.setString(3, customer1.getName());
            myStatement.setLong(4,customer1.getPhone());
            myStatement.setString(5, customer1.getCity());
            res = myStatement.executeUpdate();
            dbCon.close();
            myStatement.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }
    public static int updateCustomerData(String pswrd,String Name,int id){
        int res =0;
        try{

            Connection dbCon = DbCon.getDbCon( );
            PreparedStatement preparedStatement = dbCon.prepareStatement("update Customer set pswrd =?,Name=? where id=?");
            preparedStatement.setString(1, pswrd);
            preparedStatement.setString(2,Name);
            preparedStatement.setLong(3,id);
            // preparedStatement.setString(4, customer1.getCity());
            //preparedStatement.setInt(5,customer1.getId());

            res=preparedStatement.executeUpdate();
            dbCon.close();
            preparedStatement.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return res;
    }
    public static int deleteCustomerData(int id){
        int res =0;
        try{

            Connection dbCon = DbCon.getDbCon( );
            PreparedStatement preparedStatement = dbCon.prepareStatement("delete from Customer where id=?");
            preparedStatement.setInt(1,id);
            res=preparedStatement.executeUpdate();
            dbCon.close();
            preparedStatement.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return res;
    }
    public static ArrayList<Customer> loadCustomerDetailsById() {
        ArrayList<Customer> customers=new ArrayList<>();
        try{
            Connection dbCon = DbCon.getDbCon();
            PreparedStatement pst = dbCon.prepareStatement("Select * from Customer ");
          //  pst.setInt(1,id);
            ResultSet resultSet = pst.executeQuery();
            if(resultSet.next()) {
                for (int i = 1; i <= 4; i++) {
                    System.out.print(resultSet.getString(i) + "\t");
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return customers;
    }
    public static Customer loadCustomerDetailsById(int id){
        Customer customer=new Customer();
        try{
            Connection dbCon = DbCon.getDbCon();
            PreparedStatement pst = dbCon.prepareStatement("Select * from Customer where id =? ");
            pst.setInt(1,id);
            ResultSet resultSet = pst.executeQuery();
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            resultSet.next();
               customer.setId(resultSet.getInt(1));
               customer.setPswrd(resultSet.getString(2));
                customer.setName(resultSet.getString(3));
                customer.setPhone(resultSet.getLong(4));
                customer.setCity(resultSet.getString(5));


        }catch (Exception e){
            e.printStackTrace();
        }
        return customer;
    }
    public static boolean isRecordExists(int id){
        boolean res = false;
        try{
            Connection dbCon = DbCon.getDbCon();
            PreparedStatement pst = dbCon.prepareStatement("Select * from Customer where id=?");
            pst.setInt(1,id);
            ResultSet resultSet = pst.executeQuery();
            res =resultSet.next();
        }catch (Exception e){
            e.printStackTrace();
        }
        return res;

    }
    public static boolean CustomerLogin(int id, String pswrd){
        boolean res =false;
        try{
            Connection dbCon = DbCon.getDbCon();
            PreparedStatement pst = dbCon.prepareStatement("Select * from Customer where id =? and pswrd=?");
            pst.setInt(1,id);
            pst.setString(2,pswrd);
            ResultSet resultSet = pst.executeQuery();
            res = resultSet.next();
        }catch (Exception e){
            e.printStackTrace();
        }
        return  res;
    }
    public static Customer forgotUserIdAndPassword(long phone){
        Customer customer=new Customer();
        try{
            Connection dbCon = DbCon.getDbCon();
            PreparedStatement pst = dbCon.prepareStatement("select id,pswrd from Customers where phone =?");
            ResultSet resultSet = pst.executeQuery();
            if(resultSet.next()==true){
                System.out.println("--Id and Password is :_---");
                System.out.print("your user id :"+resultSet.getString(1)+"\t");
                System.out.print("your password :"+resultSet.getString(1)+"\t");

            }else{
                System.out.println("Invalid Id and Password");
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return customer;
    }

}
