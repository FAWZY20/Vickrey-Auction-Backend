package com.kata.VickreyAuction.controler;

import com.kata.VickreyAuction.DTO.BiddersCreateDTO;
import com.kata.VickreyAuction.DTO.BiddersDTO;
import com.kata.VickreyAuction.model.Bidders;
import com.kata.VickreyAuction.service.BiddersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/bidders/")
public class BiddersControler {

    private final BiddersService biddersService;

    @Autowired
    public BiddersControler(BiddersService biddersService) {
        this.biddersService = biddersService;
    }

    @PostMapping
    public ResponseEntity<?> addBidders(@RequestBody BiddersCreateDTO biddersDto) {
        try {
            Bidders saved = biddersService.addItem(biddersDto);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBidders(@PathVariable UUID id) {
        try {
            BiddersDTO bidders = biddersService.getItem(id);
            return ResponseEntity.ok(bidders);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBidders(@PathVariable UUID id) {
        try {
            biddersService.deleteItem(id);
            return ResponseEntity.ok("Utilisateur supprimé avec succès");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


}
