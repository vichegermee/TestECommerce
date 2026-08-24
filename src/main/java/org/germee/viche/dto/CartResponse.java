package org.germee.viche.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class CartResponse {
    private Long id;
    private Instant createdAt;
    private Instant updatedAt;
    private List<CartItemResponse> items;
    private Integer totalItems;
    private BigDecimal totalAmount;
}