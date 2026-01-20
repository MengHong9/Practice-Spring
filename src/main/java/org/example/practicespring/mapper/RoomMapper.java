package org.example.practicespring.mapper;

import org.example.practicespring.dto.room.RoomDto;
import org.example.practicespring.dto.room.RoomResponseDto;
import org.example.practicespring.dto.room.RoomUpdateResponse;
import org.example.practicespring.entity.Room;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class RoomMapper {

    public Room toEntity(RoomDto dto) {
        Room entity = new Room();
        entity.setCapacity(dto.getCapacity());
        entity.setFloor(dto.getFloor());
        entity.setRoomName(dto.getRoomName());

        return entity;
    }

    public RoomResponseDto toDto(Room entity) {
        RoomResponseDto dto = new RoomResponseDto();
        dto.setId(entity.getId());
        dto.setCapacity(entity.getCapacity());
        dto.setFloor(entity.getFloor());
        dto.setRoomName(entity.getRoomName());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    public List<RoomResponseDto> toDtoList(List<Room> entityList) {
        if (entityList == null || entityList.isEmpty()) {
            return new ArrayList<>();
        }
        return entityList.stream().map(entity -> toDto(entity)).collect(Collectors.toList());
    }

    public void UpdateRoom(Room entity , RoomUpdateResponse dto) {
        if (entity == null || dto == null) {
            return;
        }
        entity.setCapacity(dto.getCapacity());
        entity.setFloor(dto.getFloor());
        entity.setRoomName(dto.getRoomName());
    }
}
