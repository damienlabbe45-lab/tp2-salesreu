package entite;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Table(
        name = "reserve",
        check = {
                @CheckConstraint(name = "chk_reserve_time_order", constraint = "beginning < end"),
                @CheckConstraint(name = "chk_reserve_hours_bounds", constraint = "beginning >= '08:00:00' AND end <= '18:00:00'")
        }
)
@Entity
public class Reserve {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @ManyToOne
    private Room room;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalTime beginning;

    @Column(nullable = false)
    private LocalTime end;

    public Reserve() {
    }

    public Reserve(Room room, LocalDate date, LocalTime beginning, LocalTime end) {
        this.room = room;
        this.date = date;
        this.beginning = beginning;
        this.end = end;
    }

    public String toString(){
        return room.toString() + " elle est réservée de "
                + beginning.toString() + " à " + end.toString() +
                " le " + date.toString();
    }
}
