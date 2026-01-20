package org.example.practicespring.controller;

import jakarta.validation.Valid;
import org.example.practicespring.dto.room.RoomDto;
import org.example.practicespring.dto.room.RoomUpdateResponse;
import org.example.practicespring.model.Response;
import org.example.practicespring.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping
    public ResponseEntity<Response> getAllRooms() {
        return roomService.getRoom();
    }

    @PostMapping
    public ResponseEntity<Response> addRoom(@Valid @RequestBody RoomDto dto) {
        return roomService.addRoom(dto);
    }

    @PutMapping("{id}")
    public ResponseEntity<Response> updateRoom(@Valid @RequestBody RoomUpdateResponse dto, @PathVariable("id") Long id) {
        return roomService.updateRoom(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deleteRoom(@PathVariable("id") Long id) {
        return roomService.deleteRoom(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getRoomById(@PathVariable("id") Long id) {
        return roomService.getRoomById(id);
    }

    @GetMapping("/search")
    public ResponseEntity<Response> getRoomByName(@RequestParam String roomName) {
        return roomService.getRoomByName(roomName);
    }
}
