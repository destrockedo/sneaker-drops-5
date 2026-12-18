package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SneakerService {

    private SneakerRepository sneakerRepository;

    public SneakerService(SneakerRepository sneakerRepository) {
        this.sneakerRepository = sneakerRepository;
    }

    public List<Sneaker> getAll() {
        return sneakerRepository.findAll();
    }

    public Sneaker getById(int id) {
        return sneakerRepository.findById(id).orElse(null);
    }

    public Sneaker create(Sneaker sneaker) {
        sneaker.setSneakerId(0);
        return sneakerRepository.save(sneaker);
    }

    public Sneaker update(int id, Sneaker sneaker) {

        Sneaker existingSneaker = getById(id);

        if (existingSneaker == null) {
            return null;
        }

        existingSneaker.setBrand(sneaker.getBrand());
        existingSneaker.setModel(sneaker.getModel());
        existingSneaker.setPrice(sneaker.getPrice());
        existingSneaker.setReleaseYear(sneaker.getReleaseYear());
        existingSneaker.setLimitedEdition(sneaker.isLimitedEdition());

        return sneakerRepository.save(existingSneaker);
    }

    public boolean delete(int id) {

        if (!sneakerRepository.existsById(id)) {
            return false;
        }

        sneakerRepository.deleteById(id);
        return true;
    }
}