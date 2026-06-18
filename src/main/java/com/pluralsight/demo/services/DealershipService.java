package com.pluralsight.demo.services;

import com.pluralsight.demo.models.Dealership;
import com.pluralsight.demo.repositories.DealershipRepository;
import com.pluralsight.demo.utils.DealershipSpecs;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DealershipService {

    private final DealershipRepository dealershipRepository;

    public DealershipService(DealershipRepository dealershipRepository) {
        this.dealershipRepository = dealershipRepository;
    }

    public List<Dealership> searchDealerships(
            String name,
            String address,
            String phone
    ){

        Specification<Dealership> spec = Specification.allOf();

        if(name != null && !name.isBlank()){
            spec = spec.and(DealershipSpecs.nameContains(name));
        }

        if (address != null && !address.isBlank()){
            spec = spec.and(DealershipSpecs.addressContains(address));
        }

        if(phone != null && !phone.isBlank()){
            spec = spec.and(DealershipSpecs.phoneContains(phone));
        }

        return dealershipRepository.findAll(spec);
    }

    public Optional<Dealership> getDealershipById(Long id){
        return dealershipRepository.findById(id);
    }

    public Dealership creatDealership(Dealership dealership){
        return dealershipRepository.save(dealership);
    }

    public void deleteDealership(Long id){
        dealershipRepository.deleteById(id);
    }
}
