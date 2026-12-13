package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.dto.UserBasket;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTests {

    @Mock
    ProductBasket productBasket;

    @Mock
    StorageService storageService;

    @InjectMocks
    BasketService basketService;

    @Test
    void whenStorageProductIsEmpty_ThenAddToBasketReturnsException() {
        Mockito.doReturn(Optional.empty()).when(storageService).getProductById(ArgumentMatchers.any());

        assertThrows(NoSuchProductException.class, () -> basketService.addProductToBasket(UUID.randomUUID()));
    }

    @Test
    void whenStorageProductIsNotEmpty_ThenAddToBasketSuccess() {
        UUID validId = UUID.randomUUID();
        SimpleProduct product = new SimpleProduct(validId, "TestProduct", 5);

        Mockito.doReturn(Optional.of(product)).when(storageService).getProductById(validId);

        basketService.addProductToBasket(validId);

        Mockito.verify(productBasket, Mockito.times(1)).addProduct(validId);
    }

    @Test
    void whenStorageIsEmpty_ThenGetBasketReturnsEmptyBasket() {
        Mockito.doReturn(Collections.EMPTY_MAP).when(productBasket).getAllProducts();

        UserBasket userBasket = basketService.getUserBasket();

        assertThat(userBasket.getBasketItemList()).isEmpty();
        assertThat(userBasket.getTotal()).isZero();
    }

    @Test
    void whenStorageIsNotEmpty_ThenGetBasketReturnsBasketSuccess() {
        UUID validId = UUID.randomUUID();
        int count = 3;
        double price = 5;
        SimpleProduct product = new SimpleProduct(validId, "TestProduct", price);

        Mockito.doReturn(Map.of(validId, count)).when(productBasket).getAllProducts();
        Mockito.doReturn(List.of(product)).when(storageService).getProducts();

        UserBasket userBasket = basketService.getUserBasket();

        assertThat(userBasket.getBasketItemList()).hasSize(1);
        assertThat(userBasket.getTotal()).isEqualTo(price * count);
    }

    @Test
    void whenStorageProductIsNull_ThenAddToBasketReturnsException() {
        Mockito.doReturn(null).when(storageService).getProductById(ArgumentMatchers.any());

        assertThrows(NullPointerException.class, () -> basketService.addProductToBasket(UUID.randomUUID()));
    }
}
