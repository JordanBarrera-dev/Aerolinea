package Aerolinea.taller.controller;

import Aerolinea.taller.model.Vuelo;
import Aerolinea.taller.service.VueloService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/vuelos")

public class VueloController {

private final VueloService vueloService;

    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @GetMapping
    public List<Vuelo>listarTodos(){
        return  vueloService.todosLosVuelos();
    }
    @PostMapping
    public Vuelo guardarVuelo(@RequestBody Vuelo vuelo){
        return  vueloService.guardarVuelo(vuelo);
    }
    @GetMapping("/{Id}")
    public Optional<Vuelo> buscarPorId(@PathVariable Long id){
        return vueloService.buscarId(id);
    }

}
