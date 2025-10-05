package com.example.demo.DirtyReads;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service("TicketServiceDirtyRead")
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Async
    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
    public void update() throws InterruptedException {
        Ticket ticketToNorway = new Ticket();
        ticketToNorway.setName("To Norway");
        ticketRepository.save(ticketToNorway);
        Thread.sleep(3000);
        throw new RuntimeException("hehe");
    }

    @Async
    public void show() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("Przed: " + ticketRepository.findAll());

        Thread.sleep(5000);
        System.out.println("Po: " + ticketRepository.findAll());
    }


}
