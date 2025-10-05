package com.example.demo.NoNRepeatableReads;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("TicketServiceNonRepeat")
//@Transactional
public class TicketService {

    private final TicketRepository2 ticketRepository2;

    public TicketService(TicketRepository2 ticketRepository2) {
        this.ticketRepository2 = ticketRepository2;
        save();
    }

    private void save() {
        Ticket ticketToNorway = new Ticket();
        ticketToNorway.setName("To Norway");
        ticketRepository2.save(ticketToNorway);

        Ticket ticketToFrance = new Ticket();
        ticketToFrance.setName("To France");
        ticketRepository2.save(ticketToFrance);
    }

    @Async
//    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
    public void update() throws InterruptedException {
        Ticket ticketById = ticketRepository2.findById(1L).get();
        ticketById.setName("To USA");
        Thread.sleep(2000);
        ticketRepository2.save(ticketById);
        Ticket newTicketValue = ticketRepository2.findById(1L).get();
        System.out.println("[sprawdzajaca] After Update T2: " + newTicketValue);
    }

    @Async
    public void show() throws InterruptedException {
        Ticket ticketById = ticketRepository2.findById(1L).get();
        System.out.println("After Reading T1: " + ticketById);
        Thread.sleep(5000);
        Ticket ticketById2 = ticketRepository2.findById(1L).get();
        System.out.println("After update T1: " + ticketById2);
    }


}
