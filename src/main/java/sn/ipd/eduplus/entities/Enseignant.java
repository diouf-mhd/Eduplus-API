package sn.ipd.eduplus.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "enseignants")
@Data
public class Enseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String specialite;
    private String telephone;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;
}