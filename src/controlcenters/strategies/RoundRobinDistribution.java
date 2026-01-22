package controlcenters.strategies;

import exceptions.VehicleNotInStationException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import stations.Station;
import vehicles.Vehicle;
import vehicles.vehiclestates.BrokenState;

public class RoundRobinDistribution implements DistributionStrategy {

    private int countUsableVehicles(Station station) {
        int count = 0;
        for (Vehicle v : station.getSlots()) {
            if (v != null && !(v.getState() instanceof BrokenState)) {
                count++;
            }
        }
        return count;
    }

    private Vehicle getTransferableVehicle(Station station) {
        for (Vehicle v : station.getSlots()) {
            if (v != null && !(v.getState() instanceof BrokenState)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public void distribute(ArrayList<Station> stations) {

        Queue<Station> receivers = new LinkedList<>();
        Queue<Station> fullDonors = new LinkedList<>();
        Queue<Station> partialDonors = new LinkedList<>();

        for (Station station : stations) {
            int usable = countUsableVehicles(station);
            int minRequired = station.getCapacity() / 2;

            if (usable < minRequired) {
                receivers.add(station);
            } else if (usable > minRequired) {
                if (station.getNbUsedSlots() == station.getCapacity()) {
                    fullDonors.add(station);
                } else {
                    partialDonors.add(station);
                }
            }
        }

        while (!receivers.isEmpty() &&
            (!fullDonors.isEmpty() || !partialDonors.isEmpty())) {

            Station receiver = receivers.poll();

            Station donor = !fullDonors.isEmpty()
                    ? fullDonors.poll()
                    : partialDonors.poll();

            int donorMin = donor.getCapacity() / 2;
            int receiverMin = receiver.getCapacity() / 2;

            if (countUsableVehicles(donor) <= donorMin) {
                continue;
            }

            Vehicle vehicle = getTransferableVehicle(donor);
            if (vehicle == null) {
                continue;
            }

            try {
                donor.removeVehicle(vehicle);
                receiver.addVehicle(vehicle);
            } catch (VehicleNotInStationException e) {
                continue;
            }

            if (countUsableVehicles(receiver) < receiverMin) {
                receivers.add(receiver);
            }

            if (countUsableVehicles(donor) > donorMin) {
                if (donor.getNbUsedSlots() == donor.getCapacity()) {
                    fullDonors.add(donor);
                } else {
                    partialDonors.add(donor);
                }
            }
        }
    }
}
