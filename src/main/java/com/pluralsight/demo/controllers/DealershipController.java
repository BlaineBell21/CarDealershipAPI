package com.pluralsight.demo.controllers;

import com.pluralsight.demo.models.Dealership;
import com.pluralsight.demo.services.DealershipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dealerships")
public class DealershipController {
    private final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dealership> getDealershipById(@PathVariable Long id){
        return dealershipService.getDealershipById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Dealership> searchDealerships(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String phone
    ){

        return dealershipService.searchDealerships(name, address, phone);
    }

    @PostMapping Dealership createDealership(@RequestBody Dealership dealership){
        return dealershipService.creatDealership(dealership);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDealership(Long id){
        dealershipService.deleteDealership(id);
        return ResponseEntity.noContent().build();
    }
}
