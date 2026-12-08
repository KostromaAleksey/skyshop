package org.skypro.skyshop.model.dto;

import java.util.List;

public class UserBasket {

    private final List<BasketItem> basketItemList;
    private final double total;

    public UserBasket(List<BasketItem> basketItemList) {
        this.basketItemList = basketItemList;
        this.total = basketItemList.stream().mapToDouble(i -> i.getProduct().getPrice() * i.getCount()).sum();
    }

    public List<BasketItem> getBasketItemList() {
        return basketItemList;
    }

    public double getTotal() {
        return total;
    }
}
