package com.ecommercelog.sevice; // تم التعديل لتطابق مسار المجلد الحالي عندك

import com.ecommercelog.model.Product;
import com.ecommercelog.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ProduitServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProduitService produitService; // تم تغيير اسم الكلاس ليتطابق مع تسميتك ProduitService

    @Test
    public void testGetProductById() {

        Product product = new Product();
        product.setId(1L);
        product.setName("Camera");
        product.setPrice(299.0);


        when(productRepository.findById(1L)).thenReturn(Optional.of(product));


        Product found = produitService.getProductById(1L);


        assertNotNull(found);
        assertEquals("Camera", found.getName());
        verify(productRepository, times(1)).findById(1L);
    }
}