package com.llucasmaced.ticket_booking.service;

import com.llucasmaced.ticket_booking.model.Purchase;
import com.llucasmaced.ticket_booking.model.PurchaseStatus;
import com.llucasmaced.ticket_booking.model.Ticket;
import com.llucasmaced.ticket_booking.repository.PurchaseRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PurchaseService {

    private final PurchaseRepository purchaseRepository;
    private final TicketService ticketService;

    public PurchaseService(PurchaseRepository purchaseRepository, TicketService ticketService) {
        this.purchaseRepository = purchaseRepository;
        this.ticketService = ticketService;
    }

    public Purchase registerPurchase(String userEmail, String ticketId) throws BadRequestException {
        Ticket ticket = ticketService.findById(ticketId)
                .orElseThrow(() -> new BadRequestException("Ticket doesn't exists"));
        Purchase purchase = new Purchase(ticket, userEmail, PurchaseStatus.PENDING);
        ticketService.confirmTicket(ticketId);
        purchaseRepository.save(purchase);
        return purchase;
    }

    public Optional<Purchase> findById(Long id){
        Optional<Purchase> purchase = purchaseRepository.findById(id);
        if (purchase.isEmpty()){
            new BadRequestException("Purchase doesn't exists");
        }
        return purchase;
    }

    public List<Purchase> findAll(){
        return purchaseRepository.findAll();
    }


}
