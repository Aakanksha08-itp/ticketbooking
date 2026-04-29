package com.movie.booking.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="booking")
public class BookingSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long bookingId;

    @Column(name="user_id", nullable = false)
    private long userId;

    @ManyToOne
    @JoinColumn(name="show_id" , nullable = false)
    private Shows show;

    @Enumerated(EnumType.STRING)
    @Column(name="status" , nullable = false)
    private BookingStatus status;

    @Column(name="created_at", nullable = false)
    private LocalDateTime createdAt;


}
