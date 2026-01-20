package org.example.practicespring.service;

import org.example.practicespring.dto.room.RoomDto;
import org.example.practicespring.dto.room.RoomResponseDto;
import org.example.practicespring.dto.room.RoomUpdateResponse;
import org.example.practicespring.entity.Room;
import org.example.practicespring.exception.DuplicateException;
import org.example.practicespring.exception.ResourceNotFoundException;
import org.example.practicespring.mapper.RoomMapper;
import org.example.practicespring.model.Response;
import org.example.practicespring.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private RoomMapper roomMapper;

    public ResponseEntity<Response> getRoom() {
        List<Room> rooms = roomRepository.findAll();
        List<RoomResponseDto> dtos = roomMapper.toDtoList(rooms);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200" , "success" , "successfully retrieve data" , dtos ));
    }

    public ResponseEntity<Response> addRoom(RoomDto dto) {
        if (roomRepository.existsByRoomName(dto.getRoomName())) {
            throw new DuplicateException("this room already exists with this room name : "+dto.getRoomName());
        }


        Room newRoom = roomMapper.toEntity(dto);
        roomRepository.save(newRoom);

        return ResponseEntity.status(HttpStatus.CREATED).body(Response.success("201" , "success" , "successfully add data"));
    }

    public ResponseEntity<Response> updateRoom(Long id , RoomUpdateResponse dto) {
        Room existingRoom = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This room not found with id : " + id));

        roomMapper.UpdateRoom(existingRoom , dto);
        roomRepository.save(existingRoom);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200" , "success" , "successfully update data"));
    }


    public ResponseEntity<Response> deleteRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This room not found with id : " + id));

        roomRepository.delete(room);

        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200" , "success" , "successfully delete data"));
    }

    public ResponseEntity<Response> getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("This room not found with id : " + id));




        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200" , "success" , "successfully retrieve data" , room));

    }

    public ResponseEntity<Response> getRoomByName(String roomName) {
        List<Room> room = roomRepository.findByRoomName(roomName);
        if (room.isEmpty()) {
            throw new ResourceNotFoundException("This room not found with name : " + roomName);
        }



        return ResponseEntity.status(HttpStatus.OK).body(Response.success("200" , "success" , "successfully retrieve data" , room));
    }
}
