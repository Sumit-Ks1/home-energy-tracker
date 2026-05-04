package com.project.user_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user")
@AllArgsConstructor
@NoArgsConstructor
/**
 * Entities are managed by JPA/Hibernate. They represent your database tables.
 * @NoArgsConstructor: This is mandatory for Hibernate.
 * When you call repository.findById(1), Hibernate doesn't "know" your data yet.
 * It uses this constructor to create a "blank" object in memory and then uses reflection to inject the data from the database
 * rows into the fields.If missing: Your app will crash with a HibernateException: No default constructor for entity.
 * @AllArgsConstructor: This is used by @Builder.
 * If you want to create a new User in your service layer using User.builder().name("John").build(),
 * Lombok needs this constructor to "build" the object in one go.Flow Side: This is the Database Side (Backend).
 * It stays close to the repository and database logic.
 */
@Builder
@Data
public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String address;
    private boolean alerting;
    private double energyAlertingThreshold;
}
