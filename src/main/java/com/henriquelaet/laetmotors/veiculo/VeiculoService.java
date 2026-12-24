package com.henriquelaet.laetmotors.veiculo;

import com.henriquelaet.laetmotors.veiculo.domain.Veiculo;
import com.henriquelaet.laetmotors.veiculo.dto.VeiculoRequest;
import com.henriquelaet.laetmotors.veiculo.dto.VeiculoResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;

    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public VeiculoResponse cadastrar(VeiculoRequest request){
        Veiculo veiculo = request.toEntity();
        Veiculo veiculoSalvo = repository.save(veiculo);
        return VeiculoResponse.fromEntity(veiculoSalvo);
    }

}
