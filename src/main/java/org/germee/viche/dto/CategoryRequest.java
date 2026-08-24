package org.germee.viche.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequest {

    @NotBlank(message = "Le nom de la categorie est obligatoire")
    private String name;

    private String description;

    private Long parentId;
}