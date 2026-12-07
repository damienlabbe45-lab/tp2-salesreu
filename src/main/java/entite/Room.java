package entite;

import jakarta.persistence.*;

import java.util.Collection;

@Entity
@Table(
        name = "room",
        check = {
                @CheckConstraint(name = "chk_room_capacity_positive", constraint = "capacity > 0")
        }
)
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nameRoom;

    @Column(nullable = false)
    private int capacity;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "room")
    private Collection<Reserve> reserves;

    private void setNameRoom(String nameRoom) {
        this.nameRoom = nameRoom;
    }

    private void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public Room(String nameRoom, int capacity) {
        setNameRoom(nameRoom);
        setCapacity(capacity);

    }

    public Room() {
    }

    public String toString(){
        return "La salle " +
                this.nameRoom + " a une capacité de "  +
                this.capacity + " personnes. son identifiant est " + this.id;
    }
}
