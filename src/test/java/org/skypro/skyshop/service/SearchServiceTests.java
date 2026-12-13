package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class SearchServiceTests {

    @Mock
    StorageService storageService;

    @InjectMocks
    SearchService searchService;

    @Test
    void whenStorageIsEmpty_ThenSearchReturnsEmpty() {
        Mockito.doReturn(Collections.EMPTY_LIST).when(storageService).getSearchables();

        assertThat(searchService.search("TestSearch")).isEmpty();
    }

    @Test
    void whenStorageIsNotEmpty_ThenSearchReturnsEmpty() {
        SimpleProduct product = new SimpleProduct(UUID.randomUUID(), "TestProduct", 5);
        Mockito.doReturn(List.of(product)).when(storageService).getSearchables();

        assertThat(searchService.search("TestSearch")).isEmpty();
    }

    @Test
    void whenStorageIsNotEmpty_ThenSearchReturnsSearchedResults() {
        SimpleProduct product = new SimpleProduct(UUID.randomUUID(), "TestProduct", 5);
        Mockito.doReturn(List.of(product)).when(storageService).getSearchables();

        assertThat(searchService.search("Test")).hasSize(1);
    }

    @Test
    void whenStorageIsNull_ThenSearchReturnsNullPointerException() {
        Mockito.doReturn(null).when(storageService).getSearchables();

        assertThrows(NullPointerException.class, () -> searchService.search("TestSearch"));
    }
}
