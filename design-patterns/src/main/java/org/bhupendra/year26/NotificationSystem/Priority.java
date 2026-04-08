package org.bhupendra.year26.NotificationSystem;

public enum Priority {

    LOW(3),
    MEDIUM(2),
    HIGH(1);

    private final int value;

    Priority(int v){
        this.value=v;
    }

    public int getValue(){
        return this.value;
    }

}
