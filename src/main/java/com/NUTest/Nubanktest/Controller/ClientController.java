package com.NUTest.Nubanktest.Controller;

import com.NUTest.Nubanktest.Dto.ClientDto;
import com.NUTest.Nubanktest.Entity.Client;
import com.NUTest.Nubanktest.Service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public ResponseEntity<Client> CreateClient(@RequestBody ClientDto clientDto) {
        var clientId = clientService.CreateClient(clientDto);
        return ResponseEntity.created(URI.create("/api/clients" + clientId.toString())).build();
    }

    @GetMapping
    public ResponseEntity<List<Client>> GetAll(){
        var clients = clientService.GetAll();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> GetClientById(@PathVariable("id") String id){
        var client = clientService.GetClientById(id);

        if (client.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(client.get());
        }
    }

    //PUT
    @PutMapping("/{id}")
    public ResponseEntity<Client> UpdateClient(@PathVariable("id") String id, @RequestBody ClientDto clientDto){
        clientService.UpdateClient(id, clientDto);
        return ResponseEntity.noContent().build();
    }

    //DELETE (exclusão física)
    @DeleteMapping("/{id}")
    public ResponseEntity<Client>  DeleteClient(@PathVariable("id") String id){
        var client = clientService.GetClientById(id);

        if(client.isEmpty()){
            return ResponseEntity.notFound().build();
        }else{
            clientService.DeleteClient(id);
        }
        return ResponseEntity.noContent().build();
    }
}
