package Aerolinea.taller.controller;

import Aerolinea.taller.model.Pasajero;
import Aerolinea.taller.service.PasajeroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pasajeros")

public class PasajeroController {
    private final PasajeroService pasajeroService;

    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @GetMapping
    public List<Pasajero> todosLosPasajeros(){
    return pasajeroService.todosLosPasajeros();
    }
    @PostMapping
    public Pasajero guardarPasajero(@RequestBody Pasajero pasajero){
        return pasajeroService.guardarPasajero(pasajero);
    }
    @GetMapping("/{id}")
    public Optional<Pasajero> buscarPorId(@PathVariable Long id){
        return  pasajeroService.buscarPorId(id);
    }

}
