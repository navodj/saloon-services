package com.example.saloonservices.controller;


import com.example.saloonservices.entity.Saloon;
import com.example.saloonservices.service.SaloonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
//@RequestMapping("/services-app")
public class SaloonController {

    @Autowired
    private SaloonService saloonService;

    //Get all saloons
    @GetMapping(path = "/saloons")
    public List<Saloon> getSaloons() {
        return saloonService.getSaloons();
    }

    //Get saloon by id
    @GetMapping(path = "/saloons/{saloonId}")
    public Saloon getSaloonById(@PathVariable int saloonId) {
        return saloonService.getSaloonById(saloonId);
    }

    //Create a new saloon
    @PostMapping(path = "/saloons")
    public Saloon createSaloon(@RequestBody Saloon saloon) {
        return saloonService.createSaloon(saloon);
    }

    //Update saloon details
    @PutMapping(path = "/saloons/{saloonId}")
    public Saloon updateSaloon(@PathVariable int saloonId, @RequestBody Saloon saloon) {
        return saloonService.updateSaloon(saloonId, saloon);
    }

    //Delete a saloon
    @DeleteMapping(path = "/saloons/{saloonId}")
    public void deleteSaloonById(@PathVariable int saloonId) {
        saloonService.deleteById(saloonId);
    }

    //Search saloons by name
    @GetMapping(path = "/saloons", params = "saloonName")
    public List<Saloon> searchSaloons(@RequestParam String saloonName) {
        return saloonService.searchSaloons(saloonName);
    }

    //Search saloons by name and type
    @GetMapping(path = "/saloons", params = {"saloonName", "saloonType"})
    public List<Saloon> searchSaloonsByNameType(@RequestParam String saloonName, @RequestParam String saloonType) {
        return saloonService.searchSaloonsByNameType(saloonName, saloonType);
    }
}
