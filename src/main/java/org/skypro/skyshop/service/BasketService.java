package org.skypro.skyshop.service;

import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.dto.BasketItem;
import org.skypro.skyshop.model.dto.UserBasket;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class BasketService {

    private final ProductBasket productBasket;
    private final StorageService storageService;

    @Autowired
    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProductToBasket(UUID id) {
        productBasket.addProduct(
                storageService.getProductById(id).orElseThrow(NoSuchProductException::new).getId());
    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> products = productBasket.getAllProducts();
        List<BasketItem> basketItemList = storageService.getProducts().stream()
                .filter(p -> products.containsKey(p.getId()))
                .map(p -> new BasketItem(p, products.get(p.getId()))).toList();
        return new UserBasket(basketItemList);
    }
}
