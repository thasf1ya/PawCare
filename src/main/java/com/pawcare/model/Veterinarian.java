
package com.pawcare.model;

import java.io.Serializable;

public class Veterinarian implements Serializable {

    private static final long serialVersionUID = 1L;

    private int vetId;
    private String name;
    private String specialization;
    private String contact;

    public Veterinarian(int vetId, String name,
                        String specialization, String contact) {
        this.vetId = vetId;
        this.name = name;
        this.specialization = specialization;
        this.contact = contact;
    }

    public int getVetId() {
        return vetId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getContact() {
        return contact;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return vetId + " - " + name;
    }
}
