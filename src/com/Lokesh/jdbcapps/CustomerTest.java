package com.Lokesh.jdbcapps;

public class CustomerTest {

    public static void main(String[] args) {
        // System.out.println(App2.createCustomerTable()==0?"Table is created":"Error while Creating table");
     /* Customer customer1 = new Customer(4, "112", "Vadhan", 7995825450L, "hyd");
      if(CustomerDao.isRecordExists(customer1.getId())){
            System.out.println(customer1.getId()+" is already exist pleaase try with another");
        }
        else{
            int insertQueryResult = CustomerDao.saveCustomerRecord(customer1);
            System.out.println(insertQueryResult == 1 ? insertQueryResult + " Record is Saved" : " Error while saving Record");
        }*/
        CustomerDao.loadCustomerDetailsById().forEach(x->
                System.out.println(x));

       // CustomerDao.loadCustomerDetailsById(3);
       // CustomerDao.CustomerLogin(2, "loki")

    }
}
