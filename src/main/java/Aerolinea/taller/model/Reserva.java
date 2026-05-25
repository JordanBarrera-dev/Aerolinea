package Aerolinea.taller.model;

import jakarta.persistence.*;
import jakarta.websocket.ClientEndpoint;

import java.time.LocalDateTime;

@Entity
@Table(name = "reserva")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private LocalDateTime fechaReserva;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ClaseAsiento clase;

    @ManyToOne

}
