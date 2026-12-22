package com.pluralsight.northwindtradersspringboot.model;

import jakarta.persistence.*;

//@Entity to map to a database table
//@Table to reference the table being called -- Suppliers --
//Nn columns to reference -- @Column --  are SupplierId and CompanyName
@Entity
@Table(name = "Suppliers")
public class Suppliers {

    //@Id to reference the Primary Key
    @Id

    //@GeneratedValue to have the ID created automatically
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //@Column to reference which column from the suppliers table
    @Column(name = "SupplierId")
    private Long supplierId;

    @Column(name = "CompanyName")
    private String companyName;


    //Generate getter and setter for columns
    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
