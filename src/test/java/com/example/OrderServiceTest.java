
package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    PaymentGateway gateway;

    @InjectMocks
    OrderService service;

    @Test
    void checkoutShouldReturnPaidWhenPaymentSucceeds() {

        when(gateway.charge("C-1", 100))
            .thenReturn(true);

        String result = service.checkout("C-1", 100);

        assertEquals("PAID", result);

        verify(gateway).charge("C-1", 100);
    }



   
}
