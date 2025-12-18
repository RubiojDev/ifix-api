package com.rubio.ifix.buys.provider.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDateTime;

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

    private String name;

    private String phone;

    private String email;

    private String address;

    private LocalDateTime createdAt;

    private LocalDateTime deletedAt;

    private String description;

}
