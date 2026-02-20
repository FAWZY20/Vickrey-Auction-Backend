package com.kata.VickreyAuction.service;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface InterfaceService<T> {


    public T addItem(T object);

    public T getItem(UUID idItem);

    public void deleteItem(UUID idIte);

}
