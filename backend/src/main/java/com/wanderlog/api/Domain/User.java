package com.wanderlog.api.Domain;

import jakarta.persistence.*;
import com.wanderlog.api.Enums.TravelStyle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "users")
public class User {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    @Column(unique = true)
    private String email;
    @Column(length = 1000)
    private String bio;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
    private boolean emailVerified;
    @Column(nullable = false, length = 10)
    private String locale = "fr";
    private boolean isPrivate;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    private Country homeCountry;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private java.util.Set<TravelStyle> travelStyles = new java.util.HashSet<>();

    @OneToMany(mappedBy = "user", cascade= CascadeType.ALL , orphanRemoval = true)
    private List<Visit> visits= new ArrayList<>();

    @OneToMany(mappedBy= "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Trip> trips = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SavedPlace> savedPlaces = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<TripMember> tripMemberships;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        if (createdAt == null) {
            createdAt = now;
        }
        updatedAt = now;
        if (locale == null || locale.isBlank()) {
            locale = "fr";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
