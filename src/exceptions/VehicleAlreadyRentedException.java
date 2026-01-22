package exceptions;

public class VehicleAlreadyRentedException extends Exception{
    public VehicleAlreadyRentedException(String msg){
        super(msg);
    }
}
