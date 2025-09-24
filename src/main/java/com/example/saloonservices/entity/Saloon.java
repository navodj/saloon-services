package com.example.saloonservices.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "saloon")
public class Saloon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int saloonId;

    @Column(name = "saloon_name")
    private String saloonName;

    @Column(name = "saloon_type")
    private String saloonType;

    @Column(name = "saloon_fee")
    private double saloonFee;

    @Column(name = "phone")
    private String phone;

    @Column(name = "email")
    private String email;

    // Getters and Setters
    public int getSaloonId() {
        return saloonId;
    }

    public void setSaloonId(int saloonId) {
        this.saloonId = saloonId;
    }

    public String getSaloonName() {
        return saloonName;
    }

    public void setSaloonName(String saloonName) {
        this.saloonName = saloonName;
    }

    public String getSaloonType() {
        return saloonType;
    }

    public void setSaloonType(String saloonType) {
        this.saloonType = saloonType;
    }

    public double getSaloonFee() {
        return saloonFee;
    }

    public void setSaloonFee(double saloonFee) {
        this.saloonFee = saloonFee;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
