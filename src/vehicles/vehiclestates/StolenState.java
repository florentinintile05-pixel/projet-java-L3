package vehicles.vehiclestates;
import exceptions.VehicleAlreadyStolenException;
import exceptions.VehicleCannotBeRentedException;
import exceptions.VehicleCannotBreakNowException;
import exceptions.VehicleIsNotRentedException;
import exceptions.VehicleNotBrokenException;
import stations.Station;
import users.User;

public class StolenState implements VehicleState {

    /**
     * Constructor of StolenState
     * @param vehicle the vehicle linked to this state
     */
    public StolenState() {}

    /**
     * Rent the vehicle to a user
     * @param user the user who rents the vehicle
     * @param station the station where the vehicle is stored
     */
    @Override
    public void rentTo(User user, Station station) throws VehicleCannotBeRentedException {
        throw new VehicleCannotBeRentedException("The vehicle was stolen and disapeared.");
    }

    /**
     * Deposit the vehicle to a station
     * @param user the user who deposits the vehicle
     * @param station the station where the vehicle is deposited
     */
    @Override
    public void depositTo(User user, Station station) throws VehicleIsNotRentedException {
        throw new VehicleIsNotRentedException("The vehicle is not rented and was stolen.");
    }

    /**
     * Steal the vehicle from a station
     */
    @Override
    public void getStolen(Station station) throws VehicleAlreadyStolenException{
        throw new VehicleAlreadyStolenException("The vehicle is already stolen.");
    }

    /**
     * Break the vehicle
     */
    @Override
    public void breaks() throws VehicleCannotBreakNowException {
        throw new VehicleCannotBreakNowException("The vehicle cannot break, it was stolen");
    }

    /**
     * Repair the vehicle
     */
    @Override
    public void repair() throws VehicleNotBrokenException {
        throw new VehicleNotBrokenException("The vehicle is not broken, it was stolen.");
    }
    
}