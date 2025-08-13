package org.mbc.czo.function.cart.dto;

public class CartDetailDTO {

    private Long cartItemId;

    private String itemNm;

    private int price;

    private int count;

    private String imageUrl;

    public CartDetailDTO(Long CartItemId, String itemNm, int price, int count, String imageUrl){
        this.cartItemId = CartItemId;
        this.itemNm = itemNm;
        this.price = price;
        this.count = count;
        this.imageUrl = imageUrl;
    }
}
