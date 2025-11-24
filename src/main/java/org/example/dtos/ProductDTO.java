package org.example.dtos;

import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

//@JsonIgnoreProperties(value = { "id" }, allowSetters = false) // Bloquea escritura de 'id' desde el cliente
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {

    // ID es ignorado si el cliente lo envía
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String name;

    @Size(max = 500, message = "La descripción no debe exceder los 500 caracteres")
    private String description;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que 0")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal price;

    @NotNull(message = "La cantidad disponible es obligatoria")
    @Min(value = 0, message = "La cantidad no puede ser negativa")
    private Integer quantity;

    @NotEmpty(message = "Debe especificar al menos una categoría")
    private List<@NotBlank(message = "La categoría no puede estar vacía") String> categories;

    @AssertTrue(message = "Debe aceptar los términos")
    private Boolean termsAccepted;
}