package com.example.demo.baasicTransactioanl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ReservationService {

    private final TicketRepo ticketRepo;
    private final PassengerRepo passengerRepo;
    private BigDecimal TICKET_PRICE = BigDecimal.valueOf(150);
    private ReservationService2 reservationService2;

    public ReservationService(TicketRepo ticketRepo, PassengerRepo passengerRepo, ReservationService2 reservationService2) {
        this.ticketRepo = ticketRepo;
        this.passengerRepo = passengerRepo;
        this.reservationService2 = reservationService2;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void reserveTicket(){
        Passenger passenger = new Passenger();
        passenger.setName("Adam");
        passenger.setAccountBalance(BigDecimal.valueOf(200));
        passengerRepo.save(passenger);

        try {
            reservationService2.reserveTicket2();
        }
        catch (Exception exception){
            System.out.println(exception);
        }

    }

    private boolean validateCreditLimit(BigDecimal accountBalance) {
        if (accountBalance.compareTo(TICKET_PRICE) < 0){
            throw new CreditLimitException();
        }

        return true;
    }

    @Transactional
    public void save(){
        Ticket ticket = new Ticket();
        ticket.setName("To Canada");
        ticketRepo.save(ticket);

        Ticket ticket2 = new Ticket();
        ticket.setName("To Canada");
        ticketRepo.save(ticket2);

        System.out.println(10/0);
    }

}
