package h2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Bus {
    public ArrayList<Passenger> passengers;

    public Bus() {
        this.passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        passengers.removeIf(passenger ->
                passenger.planned == passenger.visited);
    }

    public void nextStop() {
        nextStop(new Passenger[0]);
    }

    public void nextStop(Passenger[] boarding) {
        for (Passenger passenger : passengers) {
            passenger.visited++;
        }
        exitBus();
        for (Passenger passenger : boarding) {
            enterBus(passenger);
        }
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removePassengers = new ArrayList<>();
        for (Passenger passenger : passengers) {
            if (!passenger.ticket) removePassengers.add(passenger);
        }
        passengers.removeAll(removePassengers);
        return removePassengers;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        List<String> names = Arrays.asList(passengerNames);
        List<Passenger> passengersToMove = passengers.stream()
                .filter(passenger -> names.contains(passenger.name))
                .toList();

        passengersToMove.forEach(otherBus::enterBus);
        passengers.removeAll(passengersToMove);
    }
}