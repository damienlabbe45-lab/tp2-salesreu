package dao;

import entite.Reserve;
import entite.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface ReserveRepository extends JpaRepository<Reserve,Long> {

    List<Reserve> findReserveByRoom(Room room);

    List<Reserve> findReserveByDate(LocalDate date);

    List<Reserve> findReserveByRoomCapacity(int capacity);

    List<Reserve> findByRoomCapacityGreaterThanEqual(int capacity);

    @Query(
            nativeQuery = true,
            value = """
        SELECT EXISTS (
            SELECT 1
            FROM reserve
            WHERE room_id = :roomId
              AND date = :date
              AND :beg < end
              AND :end > beginning
        )
        """
    )
    boolean hasConflict(
            @Param("roomId") Long roomId,
            @Param("date") LocalDate date,
            @Param("beg") LocalTime beginning,
            @Param("end") LocalTime end
    );

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT INTO reserve(room_id, date, beginning, end) SELECT id, :date, :beg, :end" +
            " FROM room WHERE name_room = :name")
    void insertReserve(@Param("name") String name,
                       @Param("date") LocalDate date,
                       @Param("beg") LocalTime beginning,
                       @Param("end") LocalTime end);

    void deleteByRoomAndDateAndBeginningAndEnd(Room room, LocalDate date, LocalTime beginning, LocalTime end);

}
