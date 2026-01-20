package org.example.practicespring.dto.room;


import com.fasterxml.jackson.annotation.JsonProperty;
import org.hibernate.validator.constraints.Range;

public class RoomUpdateResponse {


    @Range(min = 10, max = 20, message = "Capacity must be between 10 and 20")
    private int capacity;


    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    private int floor;



    @JsonProperty("room_name")
    private String roomName;

}
