package com.kata.VickreyAuction.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface InterfaceService<T, C, D> {

    public T addItem(C object);

    public D getItem(UUID idItem);

    public void deleteItem(UUID idIte);

}
