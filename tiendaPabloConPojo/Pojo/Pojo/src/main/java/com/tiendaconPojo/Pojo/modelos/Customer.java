package com.tiendaconPojo.Pojo.modelos;

public class Customer {

    private int id;
    private static int counter;
    private String firstName;
    private String lastName;

    public Customer(){

    }

    public Customer(String fi, String la){

        this.firstName = fi;
        this.lastName = la;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}
