package com.academy.hotel.hotelbookingfx.service;

import com.academy.hotel.hotelbookingfx.model.Client;
import com.academy.hotel.hotelbookingfx.repository.ClientRepository;

import java.util.List;
import java.util.Optional;

public class ClientService {
   private ClientRepository clientRepository;

    public ClientService() {
        this.clientRepository = new ClientRepository();
    }

    /**
     * ДОБАВЛЕНИЕ НОВОГО КЛИЕНТА, с проверкой по номеру паспорта
     * @param fullName
     * @param passport
     * @param email
     * @param phone
     * @return
     */
    public Client addClient(String fullName, String passport, String email,String phone){
       if (clientRepository.findByPassport(passport).isPresent()){
           System.out.println("Клиент с таким паспортом уже есть в базе");
           return null;
       }
       Client client = new Client(fullName, phone, passport, email);
       return  clientRepository.save(client);
    }

    //найти по id клиентов
    public Optional<Client> findClientById(int id){
       return clientRepository.findById(id);
    }


    //весь список клиентов
    public List<Client> getAllClients(){
        return clientRepository.findAll();
    }
}
