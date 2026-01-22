package exceptions;

public class VehicleCannotBeRentedException extends Exception{
    public VehicleCannotBeRentedException(String msg){
        super(msg);
    }
}
