package com.tka;



import jakarta.persistence.Entity;

import jakarta.persistence.Id;



@Entity

public class Mobile {



    @Id

    private int mobid;



    private String mobName;

    private String model;

    private String storage;

    private String color;

    private double price;

    private String processor;

    private String ram;

    private String battery;

    private String display;

    private String camera;

    private String operatingSystem;

    private String network;

    private String simType;

    private String launchDate;

    private String warranty;

    private String chargerType;

    private String weight;

    private String dimensions;

    private String country;

    



    public Mobile() {

        super();

    }



    public Mobile(int mobid, String mobName, String model,

            String storage, String color, double price,

            String processor, String ram, String battery,

            String display, String camera, String operatingSystem,

            String network, String simType, String launchDate,

            String warranty, String chargerType, String weight,

            String dimensions, String country) {



        this.mobid = mobid;

        this.mobName = mobName;

        this.model = model;

        this.storage = storage;

        this.color = color;

        this.price = price;

        this.processor = processor;

        this.ram = ram;

        this.battery = battery;

        this.display = display;

        this.camera = camera;

        this.operatingSystem = operatingSystem;

        this.network = network;

        this.simType = simType;

        this.launchDate = launchDate;

        this.warranty = warranty;

        this.chargerType = chargerType;

        this.weight = weight;

        this.dimensions = dimensions;

        this.country = country;

    }



    public int getMobid() { return mobid; }

    public void setMobid(int mobid) { this.mobid = mobid; }



    public String getMobName() { return mobName; }

    public void setMobName(String mobName) { this.mobName = mobName; }



    public String getModel() { return model; }

    public void setModel(String model) { this.model = model; }



    public String getStorage() { return storage; }

    public void setStorage(String storage) { this.storage = storage; }



    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }



    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }



    public String getProcessor() { return processor; }

    public void setProcessor(String processor) { this.processor = processor; }



    public String getRam() { return ram; }

    public void setRam(String ram) { this.ram = ram; }



    public String getBattery() { return battery; }

    public void setBattery(String battery) { this.battery = battery; }



    public String getDisplay() { return display; }

    public void setDisplay(String display) { this.display = display; }



    public String getCamera() { return camera; }

    public void setCamera(String camera) { this.camera = camera; }



    public String getOperatingSystem() { return operatingSystem; }

    public void setOperatingSystem(String operatingSystem) {

        this.operatingSystem = operatingSystem;

    }



    public String getNetwork() { return network; }

    public void setNetwork(String network) { this.network = network; }



    public String getSimType() { return simType; }

    public void setSimType(String simType) { this.simType = simType; }



    public String getLaunchDate() { return launchDate; }

    public void setLaunchDate(String launchDate) { this.launchDate = launchDate; }



    public String getWarranty() { return warranty; }

    public void setWarranty(String warranty) { this.warranty = warranty; }



    public String getChargerType() { return chargerType; }

    public void setChargerType(String chargerType) {

        this.chargerType = chargerType;

    }



    public String getWeight() { return weight; }

    public void setWeight(String weight) { this.weight = weight; }



    public String getDimensions() { return dimensions; }

    public void setDimensions(String dimensions) { this.dimensions = dimensions; }



    public String getCountry() { return country; }

    public void setCountry(String country) { this.country = country; }



    @Override

    public String toString() {

        return "Mobile [mobid=" + mobid +

                ", mobName=" + mobName +

                ", model=" + model +

                ", storage=" + storage +

                ", color=" + color +

                ", price=" + price +

                ", processor=" + processor +

                ", ram=" + ram +

                ", battery=" + battery +

                ", display=" + display +

                ", camera=" + camera +

                ", operatingSystem=" + operatingSystem +

                ", network=" + network +

                ", simType=" + simType +

                ", launchDate=" + launchDate +

                ", warranty=" + warranty +

                ", chargerType=" + chargerType +

                ", weight=" + weight +

                ", dimensions=" + dimensions +

                ", country=" + country + "]";

    }

}

