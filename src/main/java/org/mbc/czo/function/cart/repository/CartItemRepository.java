package org.mbc.czo.function.cart.repository;

import org.mbc.czo.function.cart.domain.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // cartId + itemId 로 조회
    Optional<CartItem> findByCart_IdAndItem_Id(Long cartId, Long itemId);
}
