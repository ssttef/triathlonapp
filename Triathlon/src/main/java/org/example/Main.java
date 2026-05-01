package org.example;

import triathlon.model.*;
import triathlon.repository.*;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Properties props = new Properties();
        try {
            props.load(Main.class.getClassLoader().getResourceAsStream("db.properties"));
            if (props.isEmpty()) {
                System.err.println("Error: db properties file is empty");
                return;
            }
        } catch (Exception e) {
            System.err.println("Error: couldn't load db properties from resources " + e);
            return;
        }

        ParticipantDbRepository participantRepo = new ParticipantDbRepository(props);
        RaceDbRepository raceRepo = new RaceDbRepository(props);
        ResultDbRepository resultRepo = new ResultDbRepository(props);
        RefereeDbRepository refereeRepo = new RefereeDbRepository(props);

        System.out.println(" Testing Participant ");
        Participant p = new Participant("David Test");
        participantRepo.add(p);

        Participant lastParticipant = null;
        for (Participant found : participantRepo.findAll()) {
            System.out.println("ID: " + found.getId() + ", Name: " + found.getName());
            lastParticipant = found;
        }

        System.out.println("\n Testing Race ");
        Race race = new Race("Swimming 500m");
        raceRepo.add(race);

        Race lastRace = null;
        for (Race r : raceRepo.findAll()) {
            System.out.println("ID: " + r.getId() + ", Race Name: " + r.getName());
            lastRace = r;
        }

        if (lastParticipant != null && lastRace != null) {
            System.out.println("\nTesting Result");
            Result res = new Result(lastParticipant.getId(), lastRace.getId(), 8.5);
            resultRepo.add(res);
            System.out.println("Result saved for Participant ID " + lastParticipant.getId());
        }

        System.out.println("\nTesting Login Referee:");
        Referee ref = refereeRepo.findByUsernameAndPassword("admin", "admin123");

        if (ref != null) {
            System.out.println("Login successful! Welcome: " + ref.getFirstName() + " " + ref.getLastName());
        } else {
            System.out.println("Login failed! Check your username and password in DB.");
        }
    }
}