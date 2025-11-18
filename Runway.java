package org.example;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.TreeSet;

public class Runway <T extends Airplane>{
    private String id;
    private TreeSet<T> avioane;
    private String utilizare;
    private String tip;
    private LocalTime ultimulUpdate;

    private enum STATUS {
        OCCUPIED,
        FREE
    };

    private STATUS status;

    public Runway(String id, String utilizare, String tip, Comparator<Airplane>comparator) {
        this.id = id;
        this.utilizare = utilizare;
        this.tip = tip;
        this.avioane = new TreeSet<T>(comparator);
        this.status = STATUS.FREE;
        this.ultimulUpdate = LocalTime.parse("00:00:00");
    }

    public void adaugaAvion(T avion) {
        if (!(avion.getTip().equals(this.tip))) {
            throw new IllegalArgumentException("Wrong plane added.");
        }
        avioane.add(avion);
    }

    public String getUtilizare() {
        return this.utilizare;
    }

    public String toString() {
        String ret = this.id + "\n";
        for (T avion : avioane)
            ret += avion.toString() + "\n";
        return ret;
    }

    public String afisareAvioane() {
        String ret = "";
        for (T avion : avioane)
            ret += avion.toString() + "\n";
        return ret;
    }

    public String getId() {
        return this.id;
    }

    public String getStatus() {
        return this.status.toString();
    }

    public T getPrimulAvion() {
        return avioane.first();
    }

    public LocalTime getUpdate() {
        return this.ultimulUpdate;
    }

    public void setUpdate(LocalTime ultimulUpdate) {
        this.ultimulUpdate = ultimulUpdate;
    }

    public void setStatus(String status) {
        this.status = STATUS.valueOf(status);
    }

    public void eliminaAvion() {
        avioane.remove(getPrimulAvion());
    }
}

