
package com.pawcare.model;

import java.io.Serializable;
import java.util.Date;

public class Appointment implements Serializable {

    private static final long serialVersionUID = 1L;

    private int appointmentId;
    private int petId;
    private int vetId;
    private Date date;
    private String reason;
    private AppointmentStatus status;

    public Appointment(int appointmentId, int petId,
                       int vetId, Date date, String reason,
                       AppointmentStatus status) {
        this.appointmentId = appointmentId;
        this.petId = petId;
        this.vetId = vetId;
        this.date = date;
        this.reason = reason;
        this.status = status;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getPetId() {
        return petId;
    }

    public int getVetId() {
        return vetId;
    }

    public Date getDate() {
        return date;
    }

    public String getReason() {
        return reason;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public void setVetId(int vetId) {
        this.vetId = vetId;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }
}
