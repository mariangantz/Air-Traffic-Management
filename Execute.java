package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Execute {
    private Map<String, Runway<? extends Airplane>> piste = new HashMap<>();
    Map<String, Airplane> avioane = new HashMap<>();
    private Comparator<Airplane> aterizare = new Comparator<Airplane>() {
        public int compare(Airplane a, Airplane b) {
            if (a.getUrgenta() && !b.getUrgenta()) {
                return -1;
            }
            if (!a.getUrgenta() && b.getUrgenta()) {
                return 1;
            }
            else {
                return a.getTimpDorit().compareTo(b.getTimpDorit());
            }
        }
    };
    private Comparator<Airplane> decolare = new Comparator<Airplane>() {
        public int compare(Airplane a, Airplane b) {
            return a.getTimpDorit().compareTo(b.getTimpDorit());
        }
    };

    public void addRunwayInUse(String comanda) {
        String[] parti = comanda.split(" - ");
        String id = parti[2];
        String utilizare = parti[3];
        String tip = parti[4];
        Comparator<Airplane> comparator = aterizare;

        if (utilizare.equals("takeoff"))
                comparator = decolare;

        if (tip.equals("narrow body"))
            piste.put(id, new Runway<NarrowBodyAirplane>(id, utilizare, tip, comparator));
        else piste.put(id, new Runway<WideBodyAirplane>(id, utilizare, tip, comparator));
    }

    public void allocatePlane(String comanda) throws IncorrectRunwayException {
        String[] parti = comanda.split(" - ");
        String timestamp = parti[0];
        String tip = parti[2];
        String model = parti[3];
        String idZbor = parti[4];
        String plecare = parti[5];
        String destinatie = parti[6];
        String timpDorit = parti[7];
        String idPista = parti[8];


        Runway<? extends Airplane> pistaVerificare = piste.get(idPista);
        if ((destinatie.equals("Bucharest") && pistaVerificare.getUtilizare().equals("takeoff"))  || (plecare.equals("Bucharest") && pistaVerificare.getUtilizare().equals("landing")))
            throw new IncorrectRunwayException(timestamp + " | The chosen runway for allocating the plane is incorrect");

        if (tip.equals("wide body")) {
            Runway<WideBodyAirplane> pista = (Runway<WideBodyAirplane>) piste.get(idPista);
            WideBodyAirplane avion = new WideBodyAirplane(model, idZbor, tip, plecare, destinatie, timpDorit);
            if (parti.length == 10)
                avion.setUrgenta(true);
            pista.adaugaAvion(avion);
            avioane.put(idZbor, avion);
        }
        else {
            Runway<NarrowBodyAirplane> pista = (Runway<NarrowBodyAirplane>) piste.get(idPista);
            NarrowBodyAirplane avion = new NarrowBodyAirplane(model, idZbor, tip, plecare, destinatie, timpDorit);
            if (parti.length == 10)
                avion.setUrgenta(true);
            pista.adaugaAvion(avion);
            avioane.put(idZbor, avion);
        }
    }

    public void runwayInfo(String comanda, String fisier) {
        String[] parti = comanda.split(" - ");
        String timestamp = parti[0];
        LocalTime timp = LocalTime.parse(parti[0]);
        String id = parti[2];
        String sursa = "src/main/resources/" + fisier + "/runway_info_" + id + "_" + timestamp.replace(":","-") + ".out";

        Runway<? extends Airplane> pista = piste.get(id);
        if (pista.getUtilizare().equals("landing") && timp.isAfter(pista.getUpdate().plusMinutes((10))))
            pista.setStatus("FREE");
        if (pista.getUtilizare().equals("takeoff") && timp.isAfter(pista.getUpdate().plusMinutes((5))))
            pista.setStatus("FREE");


        try (PrintWriter writer = new PrintWriter(new FileWriter(sursa, true))) {
            writer.println(pista.getId() + " - " + pista.getStatus());
            writer.print(pista.afisareAvioane());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void flightInfo(String comanda, String fisier) {
        String sursa = "src/main/resources/" + fisier + "/flight_info.out";
        String[] parti = comanda.split(" - ");
        String timestamp = parti[0];
        String id = parti[2];

        Airplane avion = avioane.get(id);
        try (PrintWriter writer = new PrintWriter(new FileWriter(sursa, true))) {
            writer.println(timestamp + " | " + avion.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void permissionForManeuver(String comanda) throws UnavailableRunwayException {
        String[] parti = comanda.split(" - ");
        LocalTime timestamp = LocalTime.parse(parti[0]);
        String id = parti[2];

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        Runway<? extends Airplane> pista = piste.get(id);

        if (pista.getUtilizare().equals("landing") && timestamp.isBefore(pista.getUpdate().plusMinutes((11))))
            throw new UnavailableRunwayException(timestamp.format(formatter) + " | The chosen runway for maneuver is currently occupied");
        if (pista.getUtilizare().equals("takeoff") && timestamp.isBefore(pista.getUpdate().plusMinutes((6))))
            throw new UnavailableRunwayException(timestamp.format(formatter) + " | The chosen runway for maneuver is currently occupied");

        pista.setStatus("OCCUPIED");
        pista.setUpdate(timestamp);

        Airplane avion = pista.getPrimulAvion();
        avion.setTimpConcret(timestamp);

        if (pista.getUtilizare().equals("landing"))
            avion.setStatus("LANDED");
        else avion.setStatus("DEPARTED");

        pista.eliminaAvion();
    }
}
