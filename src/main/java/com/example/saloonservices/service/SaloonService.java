package com.example.saloonservices.service;


import com.example.saloonservices.entity.Saloon;
import com.example.saloonservices.repository.SaloonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SaloonService {

    @Autowired
    private SaloonRepository saloonRepository;

    public List<Saloon> getSaloons() {
        return saloonRepository.findAll();
    }

    public Saloon getSaloonById(int saloonId) {
        Optional<Saloon> saloon = saloonRepository.findById(saloonId);
        return saloon.orElse(null);
    }

    public Saloon createSaloon(Saloon saloon) {
        return saloonRepository.save(saloon);
    }

    public void deleteById(int saloonId) {
        saloonRepository.deleteById(saloonId);
    }

    public Saloon updateSaloon(int saloonId, Saloon saloon) {
        Optional<Saloon> optSaloon = saloonRepository.findById(saloonId);
        if (optSaloon.isPresent()) {
            Saloon existingSaloon = optSaloon.get();
            existingSaloon.setSaloonName(saloon.getSaloonName());
            existingSaloon.setSaloonType(saloon.getSaloonType());
            existingSaloon.setSaloonFee(saloon.getSaloonFee());
            existingSaloon.setPhone(saloon.getPhone());
            existingSaloon.setEmail(saloon.getEmail());
            return saloonRepository.save(existingSaloon);
        }
        return null;
    }

    public List<Saloon> searchSaloons(String saloonName) {
        return saloonRepository.searchSaloons(saloonName);
    }

    public List<Saloon> searchSaloonsByNameType(String saloonName, String saloonType) {
        return saloonRepository.searchSaloonsByNameType(saloonName, saloonType);
    }
}

