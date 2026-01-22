package helpers;

import exceptions.WrongObservableTypeException;

public interface Observer {

    public void update(Observable observable) throws WrongObservableTypeException;
    
}
