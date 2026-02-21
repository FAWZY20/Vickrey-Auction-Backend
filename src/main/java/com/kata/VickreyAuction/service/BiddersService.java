package com.kata.VickreyAuction.service;

import com.kata.VickreyAuction.DTO.BiddersCreateDTO;
import com.kata.VickreyAuction.DTO.BiddersDTO;
import com.kata.VickreyAuction.model.Bidders;
import com.kata.VickreyAuction.repository.BiddersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class BiddersService implements InterfaceService<Bidders, BiddersCreateDTO, BiddersDTO>{

    private final BiddersRepository biddersRepository;

    @Autowired
    public BiddersService(BiddersRepository biddersRepository) {
        this.biddersRepository = biddersRepository;
    }

    @Override
    public Bidders addItem(BiddersCreateDTO biddersDto) throws IllegalArgumentException {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        Bidders existing = biddersRepository.findByEmail(biddersDto.getEmail());

        if (existing != null) {
            throw new IllegalArgumentException("L'utilisateur existe déjà");
        }

        Bidders bidders = new Bidders();
        bidders.setNom(biddersDto.getNom());
        bidders.setPrenom(biddersDto.getPrenom());
        bidders.setEmail(biddersDto.getEmail());
        bidders.setMdp(passwordEncoder.encode(biddersDto.getMdp()));

        return biddersRepository.save(bidders);
    }

    @Override
    public BiddersDTO getItem(UUID idBidders) throws IllegalArgumentException {
        Bidders bidders = biddersRepository.findById(idBidders)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));

        BiddersDTO biddersDTO = new BiddersDTO();
        biddersDTO.setEmail(bidders.getEmail());
        biddersDTO.setNom(bidders.getNom());

        return biddersDTO;
    }

    @Override
    public void deleteItem(UUID idBidders) throws IllegalArgumentException {
        if (!biddersRepository.existsById(idBidders)) {
            throw new IllegalArgumentException("Utilisateur introuvable");
        }
        biddersRepository.deleteById(idBidders);
    }
}
