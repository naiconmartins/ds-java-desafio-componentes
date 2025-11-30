package com.devsuperior.desafio_componentes.services;

import com.devsuperior.desafio_componentes.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public double total(Order order) {
        double discount = 1 - (order.getDiscount() / 100);
        double basicWithDiscount = order.getBasic() * discount;

        double shipping = shippingService.shipment(order);

        return basicWithDiscount + shipping;
    }

}
