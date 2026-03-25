package com.llucasmaced.ticket_booking.service;

import com.llucasmaced.ticket_booking.model.Event;
import com.llucasmaced.ticket_booking.model.Ticket;
import com.llucasmaced.ticket_booking.model.TicketStatus;
import com.llucasmaced.ticket_booking.repository.TicketRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final EventService eventService;

    public TicketService(TicketRepository ticketRepository, EventService eventService) {
        this.ticketRepository = ticketRepository;
        this.eventService = eventService;
    }

    public Ticket registerTicket(String eventId) throws BadRequestException {
        Event event = eventService.findById(eventId)
                .orElseThrow(() -> new BadRequestException("Event doesn't exists"));
        Ticket ticket = new Ticket(UUID.randomUUID().toString(), event, TicketStatus.RESERVED);
        eventService.decreaseQuatitity(eventId);
        ticketRepository.save(ticket);
        return ticket;
    }

    public Optional<Ticket> findById(String id){
        Optional<Ticket> ticket = ticketRepository.findById(id);
        if (ticket.isEmpty()) {
            new BadRequestException("Ticket doesn't exists");
        }
        return ticket;
    }

    public List<Ticket> findAll(){
        return ticketRepository.findAll();
    }

    public void confirmTicket(String id) throws BadRequestException {
        Ticket ticket = findById(id)
                .orElseThrow(() -> new BadRequestException("Ticket doesn't exists"));
        ticket.setStatus(TicketStatus.SOLD);
        ticketRepository.save(ticket);
    }



}
