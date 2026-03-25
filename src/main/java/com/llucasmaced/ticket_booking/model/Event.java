package com.llucasmaced.ticket_booking.model;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "event")
public class Event {

    @Version
    private Long version;

    @Id
    private String id;

    @Column(name = "name")
    private String name;

    @Column(name = "date_event")
    private LocalDateTime dateEvent;

    @Column(name = "total_tickets")
    private Long totalTickets;

    @Column(name = "available_tickets")
    private Long availableTickets;

    @OneToMany(mappedBy = "event")
    private List<Ticket> tickets;

    public Event(String id, String name, LocalDateTime dateEvent, Long totalTickets, Long availableTickets) {
        this.id = id;
        this.name = name;
        this.dateEvent = dateEvent;
        this.totalTickets = totalTickets;
        this.availableTickets = availableTickets;
    }

    public Event() {
    }

    public LocalDateTime getDateEvent() {
        return dateEvent;
    }

    public void setDateEvent(LocalDateTime dateEvent) {
        this.dateEvent = dateEvent;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Long getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(Long totalTickets) {
        this.totalTickets = totalTickets;
    }

    public Long getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(Long availableTickets) {
        this.availableTickets = availableTickets;
    }
}
