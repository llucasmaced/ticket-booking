package com.llucasmaced.ticket_booking.controller;

import com.llucasmaced.ticket_booking.dto.PurchaseRegisterDTO;
import com.llucasmaced.ticket_booking.model.Purchase;
import com.llucasmaced.ticket_booking.service.PurchaseService;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/purchases")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PostMapping
    private ResponseEntity<?> registerPurchase(@RequestBody PurchaseRegisterDTO data) throws BadRequestException {
        Purchase purchase = purchaseService.registerPurchase(data.userEmail(), data.ticketId());
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(purchase.getId())
                .toUri();
        return ResponseEntity.created(uri).body(purchase);
    }


    @GetMapping
    private Optional<Purchase> findById(@PathVariable Long id){
        return purchaseService.findById(id);
    }

    @GetMapping("{id}")
    private List<Purchase> findAll(){
        return purchaseService.findAll();
    }

}
