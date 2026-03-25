package com.llucasmaced.ticket_booking.model;

import jakarta.persistence.*;

import java.util.Optional;

@Entity
@Table(name = "purchase")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;

    @Column(name = "user_email")
    private String userEmail;

    @Enumerated(EnumType.STRING)
    private PurchaseStatus status;

    public Purchase(Ticket ticket, String userEmail, PurchaseStatus status) {
        this.ticket = ticket;
        this.userEmail = userEmail;
        this.status = status;
    }
    public Purchase() {}

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public PurchaseStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseStatus status) {
        this.status = status;
    }
}
