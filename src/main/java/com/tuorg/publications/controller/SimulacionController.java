package com.tuorg.publications.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tuorg.publications.dto.SimulacionRequestDTO;
import com.tuorg.publications.dto.SimulacionResponseDTO;
import com.tuorg.publications.entity.Simulacion;
import com.tuorg.publications.repository.SimulacionRepository;
import com.tuorg.publications.service.SimulacionService;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/simulaciones")
public class SimulacionController {

    private final SimulacionRepository simulacionRepository;

        private final SimulacionService service;

    public SimulacionController(SimulacionService service, SimulacionRepository simulacionRepository){
            this.service = service;
            this.simulacionRepository = simulacionRepository;

    }

    @PostMapping
    public SimulacionResponseDTO simular (@RequestBody SimulacionRequestDTO request){
        return service.simular(request);
    }

    @GetMapping("/{usuarioId")
    public List<Simulacion> historial(@PathVariable UUID usuarioId){
        return simulacionRepository.findByUsuarioId(usuarioId);
    }
    
    

}
