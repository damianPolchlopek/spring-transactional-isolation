package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringTransactionExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringTransactionExampleApplication.class, args);
	}

//	private final ReservationService reservationService;
//
//	public SpringTransactionExampleApplication(ReservationService reservationService) {
//		this.reservationService = reservationService;
//	}
//
////	@EventListener(ApplicationReadyEvent.class)
//	public void get(){
//		reservationService.reserveTicket();
//	}
}
