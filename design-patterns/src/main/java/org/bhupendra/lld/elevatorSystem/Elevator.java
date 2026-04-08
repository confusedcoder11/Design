package org.bhupendra.lld.elevatorSystem;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class Elevator {
    private int id;
    private int capacity;
    @Getter
    private int currentFloor;
    @Getter
    private Direction direction;
    private List<Request> requests;
    private volatile boolean running;


    public Elevator(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.currentFloor = 0;
        this.direction = Direction.IDLE;
        this.requests = new ArrayList<>();
        running = true;
    }

    public synchronized void addRequest(Request request) {
        this.requests.add(request);
        notifyAll();
    }
    public void run(){
        processNextRequests();
    }

    private synchronized void processNextRequests(){
        while (running){
            while (requests.isEmpty() && running) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            while(!requests.isEmpty()){
                Request request = getNextRequest();
                processNextRequest(request);
            }
        }
    }

    private synchronized Request getNextRequest(){
        while (requests.isEmpty()){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return requests.removeFirst();
    }

    private synchronized void processNextRequest(Request currentRequest) {
        direction = currentRequest.getDirection();

        moveToFloor(currentRequest.getSourceFloor());
        openDoor();
        closeDoor();

        moveToFloor(currentRequest.getDestinationFloor());
        openDoor();
        closeDoor();
    }

    private void moveToFloor(int destinationFloor) {
        while(currentFloor != destinationFloor) {
            if(currentFloor<destinationFloor){
                currentFloor++;
                direction = Direction.UP;
            }else{
                currentFloor--;
                direction = Direction.DOWN;
            }
            try {
                Thread.sleep(500); // Simulate travel time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Elevator " + id + " reached floor " + currentFloor);
        }
    }

    public void openDoor(){
        System.out.println("Elevator " + id + " opening doors at floor " + currentFloor);
    }
    public void closeDoor(){
        System.out.println("Elevator " + id + " closing doors at floor " + currentFloor);
    }

    public synchronized void shutDown(){
        running = false;
        notify();
    }
}
