package helpers;

import exceptions.WrongObserverTypeException;

public interface Observable {

    public void notify(Observer observer) throws WrongObserverTypeException;
    
}
