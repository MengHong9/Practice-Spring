package org.example.practicespring.dto.room;


import com.fasterxml.jackson.annotation.JsonProperty;
import org.hibernate.validator.constraints.Range;


public class RoomDto {
    private Long id;



    @Range(min = 10, max = 20, message = "Capacity must be between 10 and 20")
    private int capacity;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    @JsonProperty("room_name")
    private String roomName;


    private int floor;
}
