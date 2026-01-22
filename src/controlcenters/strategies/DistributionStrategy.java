package controlcenters.strategies;

import java.util.ArrayList;

import stations.Station;

public interface DistributionStrategy {

    public void distribute(ArrayList<Station> stations);
    
}
