package dev.capgemini.backend.springboot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "terrain")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Terrain {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer quantite;
    private String nom;
    private String description;

    @OneToOne(mappedBy = "terrain", cascade = CascadeType.ALL, orphanRemoval = true)
    private Coordonnees coordonnees;

    @OneToMany(mappedBy = "terrain", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    // Overrides Lombok's @Setter to link both sides in memory
    public void setCoordonnees(Coordonnees coordonnees) {
        if (coordonnees == null) {
            if (this.coordonnees != null) {
                this.coordonnees.setTerrain(null);
            }
        } else {
            coordonnees.setTerrain(this);
        }
        this.coordonnees = coordonnees;
    }
}
