package com.llucasmaced.ticket_booking.model;

import jakarta.persistence.*;

import java.util.Optional;

@Entity
@Table(name = "ticket")
public class Ticket {

    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;


    public Ticket(String id, Event event, TicketStatus status) {
        this.id = id;
        this.event = event;
        this.status = status;
    }

    public Ticket() {
    }
    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


}
