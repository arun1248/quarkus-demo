package com.example;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Table(name = "users")
@Entity // <--- Tells Hibernate: "This class maps to a Database Table"
public class User extends PanacheEntity {

    // Public fields?! Yes, this is the "Panache" style.
    // Quarkus auto-generates getters/setters effectively at compile time.
    public String name;
    public String email;

    // Note: You don't need an 'id' field.
    // 'PanacheEntity' already has a generated Long ID built-in!
}
