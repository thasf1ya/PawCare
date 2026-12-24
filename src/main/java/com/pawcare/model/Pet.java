package com.pawcare.model;

import java.io.Serializable;

public class Pet implements Serializable {

    private static final long serialVersionUID = 1L;

    private int petId;
    private String name;
    private AnimalType type;
    private int age;
    private String ownerName;
    private String contact;

    public Pet(int petId, String name, AnimalType type,
               int age, String ownerName, String contact) {
        this.petId = petId;
        this.name = name;
        this.type = type;
        this.age = age;
        this.ownerName = ownerName;
        this.contact = contact;
    }

    public int getPetId() {
        return petId;
    }

    public String getName() {
        return name;
    }

    public AnimalType getType() {
        return type;
    }

    public int getAge() {
        return age;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getContact() {
        return contact;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(AnimalType type) {
        this.type = type;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return petId + " - " + name;
    }
}
