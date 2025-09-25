package com.gmail.moeez.spring.Backend.Models;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class testModel {
    String name;
    String fathersName;
    String city;

    public testModel() {
    }

    public testModel(String name, String fathersName, String city) {
        this.name = name;
        this.fathersName = fathersName;
        this.city = city;
    }

    public testModel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFathersName() {
        return fathersName;
    }

    public void setFathersName(String fathersName) {
        this.fathersName = fathersName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return  name + " " + fathersName + " " + city;
    }
}
