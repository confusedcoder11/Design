package org.bhupendra.lld.elevatorSystem;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ElevatorController controller = ElevatorController.getInstance(3, 10);
        controller.requestElevator(5, 10);
        controller.requestElevator(3, 7);
        controller.requestElevator(8, 2);
        controller.requestElevator(1, 9);

        Thread.sleep(10000);

        controller.shutDownAllElevators();
    }
}
