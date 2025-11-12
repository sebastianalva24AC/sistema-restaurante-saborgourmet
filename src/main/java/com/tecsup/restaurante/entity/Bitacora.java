package com.tecsup.restaurante.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bitacora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBitacora;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(nullable = false, length = 500)
    private String accion;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @Column(length = 100)
    private String entidad;

    @Column(length = 20)
    private String tipoOperacion; // CREATE, UPDATE, DELETE

    @Column(length = 50)
    private String ipAddress;

    @PrePersist
    protected void onCreate() {
        fechaHora = LocalDateTime.now();
    }
}