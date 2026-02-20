package com.kata.VickreyAuction.repository;

import com.kata.VickreyAuction.model.Bidders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BiddersRepository extends JpaRepository<Bidders, UUID> {

    Bidders findByEmail(String email);
}
