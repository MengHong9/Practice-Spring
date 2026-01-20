package org.example.practicespring.repository;

import org.example.practicespring.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    Boolean existsByRoomName(String roomName);

    List<Room> findByRoomName(String roomName);




}
