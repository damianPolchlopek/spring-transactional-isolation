package com.example.demo.NoNRepeatableReads;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.sql.SQLException;

@Component("RunNonRepeat")
public class RunNonRepeat {

    private final TicketService ticketService;


    public RunNonRepeat(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void get() throws SQLException, InterruptedException {
        System.out.println("Run me dirty!");
        ticketService.update();
        ticketService.show();
    }
}
