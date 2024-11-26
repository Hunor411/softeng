package edu.bbte.softneg.dhim2228.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "teacher")
public class Teacher {
    @Id
    private int id;

    private String name;
}
