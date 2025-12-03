package com.Lokesh.jdbcapps;

public class Customer {
    private int id;
    private String pswrd;
    private String name;
    private  Long phone;
    private String city;
    public Customer(){

    }

    public Customer(int id, String pswrd, String name, Long phone, String city) {
        this.id = id;
        this.pswrd = pswrd;
        this.name = name;
        this.phone = phone;
        this.city = city;
    }




    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPswrd() {
        return pswrd;
    }

    public void setPswrd(String pswrd) {
        this.pswrd = pswrd;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", pswrd='" + pswrd + '\'' +
                ", name='" + name + '\'' +
                ", phone=" + phone +
                ", city='" + city + '\'' +
                '}';
    }
}
