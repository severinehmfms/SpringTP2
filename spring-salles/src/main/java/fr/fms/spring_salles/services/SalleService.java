package fr.fms.spring_salles.services;

import fr.fms.spring_salles.dao.SalleRepository;
import org.springframework.stereotype.Service;

@Service
public class SalleService {

    private final SalleRepository salleRepository;

    public SalleService(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }
}
