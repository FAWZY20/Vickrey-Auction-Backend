package com.kata.VickreyAuction.service;

import com.kata.VickreyAuction.controler.BiddersControler;
import com.kata.VickreyAuction.model.Bidders;
import com.kata.VickreyAuction.repository.BiddersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class BiddersService implements InterfaceService<Bidders>{

    private final BiddersRepository biddersRepository;

    @Autowired
    public BiddersService(BiddersRepository biddersRepository) {
        this.biddersRepository = biddersRepository;
    }

    @Override
    public Bidders addItem(Bidders bidders) throws IllegalArgumentException {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        Bidders existing = biddersRepository.findByEmail(bidders.getEmail());

        if (existing != null) {
            throw new IllegalArgumentException("L'utilisateur existe déjà");
        }

        // Hash du mot de passe
        bidders.setMdp(passwordEncoder.encode(bidders.getMdp()));
        return biddersRepository.save(bidders);
    }

    @Override
    public Bidders getItem(UUID idBidders) throws IllegalArgumentException {
        return biddersRepository.findById(idBidders)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
    }

    @Override
    public void deleteItem(UUID idBidders) throws IllegalArgumentException {
        if (!biddersRepository.existsById(idBidders)) {
            throw new IllegalArgumentException("Utilisateur introuvable");
        }
        biddersRepository.deleteById(idBidders);
    }
}
