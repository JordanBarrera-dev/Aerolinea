package Aerolinea.taller.service;

import Aerolinea.taller.model.Pasajero;
import Aerolinea.taller.repository.PasajeroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PasajeroService {

    private final PasajeroRepository pasajeroRepository;

    public PasajeroService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    public List<Pasajero> todosLosPasajeros(){
        return pasajeroRepository.findAll();

    }
    public Pasajero guardarPasajero(Pasajero pasajero){
        return pasajeroRepository.save(pasajero);
    }
    public Optional<Pasajero> buscarPorId(Long id){
        return pasajeroRepository.findById(id);
    }


}
