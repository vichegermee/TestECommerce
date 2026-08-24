package org.germee.viche.service;

import lombok.RequiredArgsConstructor;
import org.germee.viche.dto.CartItemRequest;
import org.germee.viche.dto.CartItemResponse;
import org.germee.viche.dto.CartItemUpdateRequest;
import org.germee.viche.dto.CartResponse;
import org.germee.viche.exception.ResourceNotFoundException;
import org.germee.viche.model.Cart;
import org.germee.viche.model.CartItem;
import org.germee.viche.model.Product;
import org.germee.viche.repository.CartRepository;
import org.germee.viche.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartResponse create() {
        Cart cart = new Cart();
        return toResponse(cartRepository.save(cart));
    }

    public CartResponse findById(Long cartId) {
        return toResponse(getCartOrThrow(cartId));
    }

    public void delete(Long cartId) {
        Cart cart = getCartOrThrow(cartId);
        cartRepository.delete(cart);
    }

    public CartResponse addItem(Long cartId, CartItemRequest request) {
        Cart cart = getCartOrThrow(cartId);
        Product product = getProductOrThrow(request.getProductId());
        //TODO
        return toResponse(cartRepository.save(cart));
    }

    //TODO
    public CartResponse updateItemQuantity(Long cartId, Long itemId, CartItemUpdateRequest request) {
        Cart cart = getCartOrThrow(cartId);
        CartItem item = getItemOrThrow(cart, itemId);

        //TODO

        return toResponse(cartRepository.save(cart));
    }

    public CartResponse removeItem(Long cartId, Long itemId) {
        Cart cart = getCartOrThrow(cartId);
        CartItem item = getItemOrThrow(cart, itemId);

        cart.removeItem(item);

        return toResponse(cartRepository.save(cart));
    }

    private Cart getCartOrThrow(Long cartId) {
        return cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Panier introuvable avec l'id " + cartId));
    }

    private Product getProductOrThrow(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable avec l'id " + productId));
    }

    private CartItem getItemOrThrow(Cart cart, Long itemId) {
        return cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Ligne de panier introuvable avec l'id " + itemId + " dans le panier " + cart.getId()));
    }

    //TODO
    private CartResponse toResponse(Cart cart) {
        return CartResponse.builder()
                .build();
    }

    //TODO
    private CartItemResponse toItemResponse(CartItem item) {
        return CartItemResponse.builder()
                .build();
    }
}
