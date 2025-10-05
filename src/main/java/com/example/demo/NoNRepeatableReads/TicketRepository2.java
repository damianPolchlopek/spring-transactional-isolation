package com.example.demo.NoNRepeatableReads;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository2 extends JpaRepository<Ticket, Long> {
}
