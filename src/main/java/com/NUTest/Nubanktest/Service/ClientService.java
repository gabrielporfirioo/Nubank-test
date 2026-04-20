package com.NUTest.Nubanktest.Service;

import com.NUTest.Nubanktest.Dto.ClientDto;
import com.NUTest.Nubanktest.Entity.Client;
import com.NUTest.Nubanktest.Repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ClientService {

    private ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    //CREATE
    public UUID CreateClient (ClientDto clientDto){
        var entity = new Client(
                clientDto.username(),
                clientDto.email(),
                clientDto.level(),
                clientDto.active()
        );

        var clientSaved = clientRepository.save(entity);
        return clientSaved.getId();
    }

    public List<Client> GetAll(){
        return clientRepository.findAll();
    }

    public Optional<Client> GetClientById(String id){
        return clientRepository.findById(UUID.fromString(id));
    }

    public void UpdateClient(String id, ClientDto clientDto){
        var clientEntity = clientRepository.findById(UUID.fromString(id));
        if(clientEntity.isPresent()){
            var client = clientEntity.get();

            if(clientDto.username() != null) client.setUsername(clientDto.username());
            if(clientDto.email() != null) client.setEmail(clientDto.email());
            if(clientDto.level() != null) client.setLevel(clientDto.level());
            if(clientDto.active() != null) client.setActive(clientDto.active());

            clientRepository.save(client);
        }
    }

    public void DeleteClient(String id){
        clientRepository.deleteById(UUID.fromString(id));
    }
}
