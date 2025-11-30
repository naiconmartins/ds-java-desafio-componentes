package com.devsuperior.desafio_componentes;

import com.devsuperior.desafio_componentes.entities.Order;
import com.devsuperior.desafio_componentes.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioComponentesApplication implements CommandLineRunner {

	@Autowired
	private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(DesafioComponentesApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Order order = new Order(2282, 800.0, 10.0);

		double total = orderService.total(order);

		System.out.println("Pedido código: " + order.code);
		System.out.println("Valor total: " + total);
	}
}
