package org.germee.viche.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemUpdateRequest {

    @NotNull(message = "La quantite est obligatoire")
    @Min(value = 1, message = "La quantite doit etre superieure ou egale a 1 (utilise DELETE pour retirer le produit)")
    private Integer quantity;
}