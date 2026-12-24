package com.henriquelaet.laetmotors.veiculo;

import com.henriquelaet.laetmotors.veiculo.domain.Veiculo;
import com.henriquelaet.laetmotors.veiculo.dto.VeiculoRequest;
import com.henriquelaet.laetmotors.veiculo.dto.VeiculoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoService service;

    public VeiculoController(VeiculoService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VeiculoResponse> cadastrar(@RequestBody VeiculoRequest request) {
        VeiculoResponse response = service.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
