package com.henriquelaet.laetmotors.veiculo.dto;

import com.henriquelaet.laetmotors.veiculo.domain.Cambio;
import com.henriquelaet.laetmotors.veiculo.domain.Combustivel;
import com.henriquelaet.laetmotors.veiculo.domain.StatusVeiculo;
import com.henriquelaet.laetmotors.veiculo.domain.Veiculo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VeiculoResponse(
        Long id,
        String marca,
        String modelo,
        String versao,
        Integer anoFabricacao,
        Integer anoModelo,
        String cor,
        Integer quilometragem,
        Combustivel combustivel,
        Cambio cambio,
        StatusVeiculo status,
        String placa,
        String chassi,
        String renavam,
        BigDecimal preco,
        String descricao,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm
) {

    public static VeiculoResponse fromEntity(Veiculo veiculo) {
        return new VeiculoResponse(
                veiculo.getId(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                veiculo.getVersao(),
                veiculo.getAnoFabricacao(),
                veiculo.getAnoModelo(),
                veiculo.getCor(),
                veiculo.getQuilometragem(),
                veiculo.getCombustivel(),
                veiculo.getCambio(),
                veiculo.getStatus(),
                veiculo.getPlaca(),
                veiculo.getChassi(),
                veiculo.getRenavam(),
                veiculo.getPreco(),
                veiculo.getDescricao(),
                veiculo.getCriadoEm(),
                veiculo.getAtualizadoEm()
        );
    }

}