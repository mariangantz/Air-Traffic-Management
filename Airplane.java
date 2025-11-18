package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Airplane {
    private String model;
    private String id;
    private String tip;
    private String plecare;
    private String destinatie;
    private LocalTime timpDorit;
    private LocalTime timpConcret;

    private enum STATUS {
        WAITING_FOR_TAKEOFF, DEPARTED,
        WAITING_FOR_LANDING, LANDED
    };
    private STATUS status;
    private boolean urgenta;

    public Airplane(String model, String id, String tip, String plecare, String destinatie, String timp) {
        this.model = model;
        this.id = id;
        this.tip = tip;
        this.plecare = plecare;
        this.destinatie = destinatie;
        if (plecare.equals("Bucharest"))
            this.status = STATUS.WAITING_FOR_TAKEOFF;
        else this.status = STATUS.WAITING_FOR_LANDING;
        this.urgenta = false;
        this.timpDorit = LocalTime.parse(timp);
        this.timpConcret = LocalTime.parse(timp);
    }

    public String toString() {
        String ret = this.model + " - " + this.id + " - " + this.plecare + " - " + this.destinatie + " - " + this.status + " - " + this.timpDorit;
        if (this.timpConcret != this.timpDorit)
            ret += " - " + this.timpConcret;
        return ret;
    }

    public String getTip() {
        return this.tip;
    }

    public String getModel() {
        return this.model;
    }

    public String getId() {
        return this.id;
    }

    public String getPlecare() {
        return this.plecare;
    }

    public String getDestinatie() {
        return this.destinatie;
    }

    public LocalTime getTimpDorit() {
        return this.timpDorit;
    }

    public LocalTime getTimpConcret() {
        return this.timpConcret;
    }

    public String getStatus() {
        return this.status.toString();
    }

    public boolean getUrgenta() {
        return this.urgenta;
    }

    public void setUrgenta(boolean urgenta) {
        this.urgenta = urgenta;
    }

    public void setStatus(String status) {
        this.status = STATUS.valueOf(status);
    }

    public void setTimpConcret(LocalTime timpConcret) {
        this.timpConcret = timpConcret;
    }
}
