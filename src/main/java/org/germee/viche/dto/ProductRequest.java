package org.germee.viche.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequest {

    @NotBlank(message = "Le nom du produit est obligatoire")
    private String name;

    @NotNull(message = "Le prix est obligatoire")
    @DecimalMin(value = "0.0", inclusive = true, message = "Le prix doit etre positif")
    private BigDecimal price;

    @NotNull(message = "La quantite en stock est obligatoire")
    @Min(value = 0, message = "La quantite en stock doit etre positive ou nulle")
    private Integer stockQuantity;
}