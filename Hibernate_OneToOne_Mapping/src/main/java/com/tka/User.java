package com.tka;



import jakarta.persistence.Entity;

import jakarta.persistence.Id;

import jakarta.persistence.JoinColumn;

import jakarta.persistence.OneToOne;

import jakarta.persistence.Transient;



@Entity

public class User {



    @Id

    private int userId;



    private String userName;

    private String email;

    private String password;

    private String city;

    private String state;

    private String country;

    private String pincode;

    private String phone;

    private String gender;

    private int age;

    private String dob;

    private String address;

    private String occupation;

    private String company;

    private String qualification;

    private String nationality;

    private String bloodGroup;

    private String registrationDate;



    @Transient

    private String temporaryInfo;



    @OneToOne

    @JoinColumn(name = "mmm")

    private Mobile mob;



    public User() {

        super();

    }



    public User(int userId, String userName, String email,

            String password, String city, String state,

            String country, String pincode, String phone,

            String gender, int age, String dob, String address,

            String occupation, String company, String qualification,

            String nationality, String bloodGroup,

            String registrationDate, String temporaryInfo,

            Mobile mob) {



        this.userId = userId;

        this.userName = userName;

        this.email = email;

        this.password = password;

        this.city = city;

        this.state = state;

        this.country = country;

        this.pincode = pincode;

        this.phone = phone;

        this.gender = gender;

        this.age = age;

        this.dob = dob;

        this.address = address;

        this.occupation = occupation;

        this.company = company;

        this.qualification = qualification;

        this.nationality = nationality;

        this.bloodGroup = bloodGroup;

        this.registrationDate = registrationDate;

        this.temporaryInfo = temporaryInfo;

        this.mob = mob;

    }



    public int getUserId() { return userId; }

    public void setUserId(int userId) { this.userId = userId; }



    public String getUserName() { return userName; }

    public void setUserName(String userName) { this.userName = userName; }



    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }



    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }



    public String getCity() { return city; }

    public void setCity(String city) { this.city = city; }



    public String getState() { return state; }

    public void setState(String state) { this.state = state; }



    public String getCountry() { return country; }

    public void setCountry(String country) { this.country = country; }



    public String getPincode() { return pincode; }

    public void setPincode(String pincode) { this.pincode = pincode; }



    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }



    public String getGender() { return gender; }

    public void setGender(String gender) { this.gender = gender; }



    public int getAge() { return age; }

    public void setAge(int age) { this.age = age; }



    public String getDob() { return dob; }

    public void setDob(String dob) { this.dob = dob; }



    public String getAddress() { return address; }

    public void setAddress(String address) { this.address = address; }



    public String getOccupation() { return occupation; }

    public void setOccupation(String occupation) { this.occupation = occupation; }



    public String getCompany() { return company; }

    public void setCompany(String company) { this.company = company; }



    public String getQualification() { return qualification; }

    public void setQualification(String qualification) { this.qualification = qualification; }



    public String getNationality() { return nationality; }

    public void setNationality(String nationality) { this.nationality = nationality; }



    public String getBloodGroup() { return bloodGroup; }

    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }



    public String getRegistrationDate() { return registrationDate; }

    public void setRegistrationDate(String registrationDate) {

        this.registrationDate = registrationDate;

    }



    public String getTemporaryInfo() { return temporaryInfo; }

    public void setTemporaryInfo(String temporaryInfo) {

        this.temporaryInfo = temporaryInfo;

    }



    public Mobile getMob() { return mob; }

    public void setMob(Mobile mob) { this.mob = mob; }



    @Override

    public String toString() {

        return "User [userId=" + userId +

                ", userName=" + userName +

                ", email=" + email +

                ", city=" + city +

                ", state=" + state +

                ", country=" + country +

                ", mob=" + mob + "]";

    }

}