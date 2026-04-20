package com.NUTest.Nubanktest.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "Contact")
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @Column(name = "name")
    private String username;

    @Column(name = "phone_number")
    private String phone_number;

    @Column(name = "active")
    private Boolean active;

    @CreationTimestamp
    private Instant creationTimeStamp;

    @UpdateTimestamp
    private Instant updateTimeStamp;

    protected Contact(){}
    public Contact(UUID id, String username, String phone_number, Boolean active, Instant creationTimeStamp, Instant updateTimeStamp) {
        this.id = id;
        this.username = username;
        this.phone_number = phone_number;
        this.active = active;
        this.creationTimeStamp = creationTimeStamp;
        this.updateTimeStamp = updateTimeStamp;
    }

}
