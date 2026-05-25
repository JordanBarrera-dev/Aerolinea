package Aerolinea.taller.service;


import Aerolinea.taller.model.Vuelo;
import Aerolinea.taller.repository.VueloRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service



public class VueloService {
    private final VueloRepository vueloRepository;

    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public List<Vuelo> todosLosVuelos(){
     return vueloRepository.findAll();
    }

    public Vuelo guardarVuelo(Vuelo vuelo){
        return vueloRepository.save(vuelo);
    }

    public Optional<Vuelo> buscarId(Long Id){
        return vueloRepository.findById(Id);
    }
}
