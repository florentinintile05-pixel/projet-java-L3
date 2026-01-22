package exceptions;

public class VehicleIsNotRentedException extends Exception{
    public VehicleIsNotRentedException(String msg){
        super(msg);
    }
}
