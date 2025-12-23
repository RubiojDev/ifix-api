package com.rubio.ifix.buys.provider.models;

import com.rubio.ifix.buys.buy.models.Buy;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un proveedor.
 * <p>
 * Contiene los siguientes datos para su almacenamiento y uso:
 * <ul>
 *     <li>{@code id}: ID del proveedor.</li>
 *     <li>{@code name}: nombre del proveedor</li>
 *     <li>{@code phone}: teléfono del proveedor.</li>
 *     <li>{@code email}: email del proveedor.</li>
 *     <li>{@code address}: dirección del proveedor.</li>
 *     <li>{@code createdAt}: fecha de creación</li>
 *     <li>{@code deletedAt}: fecha de eliminación.</li>
 *     <li>{@code description}: descripción del proveedor.</li>
 * </ul>
 */
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "providers")
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String phone;

    private String email;

    private String address;

    @Column(name = "create_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    private String description;

    //@OneToMany(mappedBy = "provider", cascade = CascadeType.ALL, orphanRemoval = true)
    @OneToMany(mappedBy = "provider")
    private List<Buy> buys = new ArrayList<>();

    @PrePersist
    private void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

}
