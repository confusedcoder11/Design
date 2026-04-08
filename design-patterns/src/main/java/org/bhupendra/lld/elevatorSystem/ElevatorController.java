package org.bhupendra.lld.elevatorSystem;

import java.util.ArrayList;
import java.util.List;

public class ElevatorController {
    private static volatile ElevatorController instance;

    private List<Elevator> elevators;


    private ElevatorController(int numOfElevators,int capacity) {
        elevators = new ArrayList<Elevator>(numOfElevators);
        for (int i = 0; i < numOfElevators; i++) {
            Elevator elevator=new Elevator(i+1,capacity);
            elevators.add(elevator);
            new Thread(elevator::run).start();
        }
    }

    public static ElevatorController getInstance(int numOfElevators,int capacity) {
        if (instance == null) {
            synchronized (ElevatorController.class) {
                if (instance == null) {
                    instance = new ElevatorController(numOfElevators,capacity);
                }
            }
        }
        return instance;
    }

    public void requestElevator(int sourceFloor,int destinationFloor){
        Request request = new Request(sourceFloor,destinationFloor);
        Elevator elevator = findOptimalElevator(sourceFloor,destinationFloor);
        elevator.addRequest(request);
    }

    private Elevator findOptimalElevator(int sourceFloor, int destinationFloor) {
        Elevator optimalElevator = null;
        Integer minDistance = Integer.MAX_VALUE;

        Direction userDirection = sourceFloor > destinationFloor ? Direction.DOWN : Direction.UP;

        // give preference to user direction
        List<Elevator> optimalElevators = elevators.stream().anyMatch(elevator -> elevator.getDirection().equals(userDirection))
                ? elevators.stream().filter(elevator -> elevator.getDirection().equals(userDirection)).toList()
                : elevators;

        for (Elevator elevator : optimalElevators) {
            Integer distance = Math.abs(elevator.getCurrentFloor() - sourceFloor);

            if(distance < minDistance) {
                minDistance = distance;
                optimalElevator = elevator;
            }
        }

        return optimalElevator;
    }

    public void shutDownAllElevators(){
        for (Elevator elevator : elevators) {
            elevator.shutDown();
        }
    }

}
