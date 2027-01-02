package com.tka;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Developer {

    @Id
    private int developerId;

    private String developerName;
    private String technology;
    private double salary;

    @ManyToOne
    @JoinColumn(name = "company_ID")
    private Company company;

    public Developer() {
    }

    public Developer(int developerId, String developerName,
            String technology, double salary) {

        this.developerId = developerId;
        this.developerName = developerName;
        this.technology = technology;
        this.salary = salary;
    }

    public int getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(int developerId) {
        this.developerId = developerId;
    }

    public String getDeveloperName() {
        return developerName;
    }

    public void setDeveloperName(String developerName) {
        this.developerName = developerName;
    }

    public String getTechnology() {
        return technology;
    }

    public void setTechnology(String technology) {
        this.technology = technology;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    @Override
    public String toString() {
        return "Developer [developerId=" + developerId
                + ", developerName=" + developerName
                + ", technology=" + technology
                + ", salary=" + salary + "]";
    }
}