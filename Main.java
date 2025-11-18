package org.example;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String sursa = "src/main/resources/" + args[0] + "/input.in";
        Execute execute = new Execute();
        try (Scanner scanner = new Scanner(new File(sursa))) {
            String exceptii = "src/main/resources/" + args[0] + "/board_exceptions.out";

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                try {
                    if (line.contains("add_runway_in_use"))
                        execute.addRunwayInUse(line);
                    else if (line.contains("allocate_plane"))
                        execute.allocatePlane(line);
                    else if (line.contains("permission_for_maneuver"))
                        execute.permissionForManeuver(line);
                    else if (line.contains("runway_info"))
                        execute.runwayInfo(line, args[0]);
                    else if (line.contains("flight_info"))
                        execute.flightInfo(line, args[0]);
                    else {
                        scanner.close();
                        break;
                    }
                }
                catch (IncorrectRunwayException | UnavailableRunwayException e) {
                    try (PrintWriter writer = new PrintWriter(new FileWriter(exceptii, true))) {
                        writer.println(e.getMessage());
                    } catch (IOException er) {
                        er.printStackTrace();
                    }
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}