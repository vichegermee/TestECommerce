package org.germee.viche.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.germee.viche.dto.CartItemRequest;
import org.germee.viche.dto.CartItemUpdateRequest;
import org.germee.viche.dto.CartResponse;
import org.germee.viche.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CartResponse create() {
        return cartService.create();
    }

    @GetMapping("/{cartId}")
    public CartResponse getById(@PathVariable Long cartId) {
        return cartService.findById(cartId);
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<Void> delete(@PathVariable Long cartId) {
        cartService.delete(cartId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{cartId}/items")
    @ResponseStatus(HttpStatus.CREATED)
    public CartResponse addItem(@PathVariable Long cartId, @Valid @RequestBody CartItemRequest request) {
        return cartService.addItem(cartId, request);
    }

    @PutMapping("/{cartId}/items/{itemId}")
    public CartResponse updateItem(@PathVariable Long cartId, @PathVariable Long itemId,
                                   @Valid @RequestBody CartItemUpdateRequest request) {
        return cartService.updateItemQuantity(cartId, itemId, request);
    }

    @DeleteMapping("/{cartId}/items/{itemId}")
    public CartResponse removeItem(@PathVariable Long cartId, @PathVariable Long itemId) {
        return cartService.removeItem(cartId, itemId);
    }
}
