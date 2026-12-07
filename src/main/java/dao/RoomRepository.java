package dao;

import entite.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findAllByOrderByCapacityAsc();

    List<Room> findAllByOrderByCapacityDesc();

    List<Room> findAll();

    @Query(nativeQuery = true, value = "SELECT * FROM room WHERE id = :id")
    Room findRoomById(@Param("id") Long id);

    @Query(nativeQuery = true, value = "SELECT name_room FROM room")
    List<String>  findAllRooms();

    @Query(nativeQuery = true, value = "SELECT id FROM room WHERE name_room = :name")
    Long findRoomIdByName(@Param("name") String name);

    @Query(
            nativeQuery = true,
            value = """
        SELECT *
        FROM room
        WHERE NOT EXISTS (
            SELECT 1
            FROM reserve r
            WHERE r.room_id = room.id
              AND r.date = :date
              AND :beginning < r.end
              AND :end > r.beginning
        )
        """
    )
    List<Room> findAvailableRooms(
            @Param("date") LocalDate date,
            @Param("beginning") LocalTime beginning,
            @Param("end") LocalTime end
    );

    @Query(
            nativeQuery = true,
            value = """
        WITH RECURSIVE dates(d) AS (
            SELECT CURRENT_DATE
            UNION ALL
            SELECT d + INTERVAL 1 DAY
            FROM dates
            WHERE d < CURRENT_DATE + INTERVAL 30 DAY
        )
        SELECT room.id, room.name_room, dates.d AS available_date
        FROM room
        CROSS JOIN dates
        WHERE NOT EXISTS (
            SELECT 1
            FROM reserve r
            WHERE r.room_id = room.id
              AND r.date = dates.d
              AND :beginning < r.end
              AND :end > r.beginning
        )
        ORDER BY dates.d, room.id
        """
    )
    List<Object[]> findRooms(
            @Param("beginning") LocalTime beginning,
            @Param("end") LocalTime end
    );

    void deleteRoomById(Long id);

    @Query(nativeQuery = true, value = "DELETE FROM room WHERE name_room = :name")
    void deleteRoomByName(@Param("name") String name);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT INTO room(name_room, capacity) VALUES(:name, :cap)")
    void insert(@Param("name") String name, @Param("cap") int cap);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE room SET name_room = :name, capacity = :cap WHERE id = :id")
    void update(@Param("name") String name, @Param("cap") int cap, @Param("id") Long id);
}
