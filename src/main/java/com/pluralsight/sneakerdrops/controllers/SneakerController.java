package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/sneakers")
@CrossOrigin
public class SneakerController {

    private SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAll() {
        return sneakerService.getAll();
    }

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id) {

        if (id <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Sneaker id must be greater than zero"
            );
        }

        Sneaker sneaker = sneakerService.getById(id);

        if (sneaker == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }

        return sneaker;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sneaker create(@RequestBody Sneaker sneaker) {
        return sneakerService.create(sneaker);
    }

    @PutMapping("/{id}")
    public Sneaker update(@PathVariable int id, @RequestBody Sneaker sneaker) {

        Sneaker updatedSneaker = sneakerService.update(id, sneaker);

        if (updatedSneaker == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }

        return updatedSneaker;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {

        if (!sneakerService.delete(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No sneaker with id " + id
            );
        }
    }
}