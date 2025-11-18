package org.example;

import java.time.format.DateTimeFormatter;

public class NarrowBodyAirplane extends Airplane {
    public NarrowBodyAirplane(String model, String id, String tip, String plecare, String destinatie, String time) {
        super(model, id, tip, plecare, destinatie, time);
    }

    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String ret = "Narrow Body - " + getModel() + " - " + getId() + " - " + getPlecare() + " - " + getDestinatie() + " - " + getStatus() + " - " + getTimpDorit().format(formatter);
        if (getStatus().equals("LANDED") || getStatus().equals("DEPARTED"))
            ret += " - " + getTimpConcret().format(formatter);
        return ret;
    }
}
