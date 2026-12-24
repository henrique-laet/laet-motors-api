package com.henriquelaet.laetmotors.veiculo.dto;

import com.henriquelaet.laetmotors.veiculo.domain.Cambio;
import com.henriquelaet.laetmotors.veiculo.domain.Combustivel;
import com.henriquelaet.laetmotors.veiculo.domain.Veiculo;

import java.math.BigDecimal;

public record VeiculoRequest(
        String marca,
        String modelo,
        String versao,
        Integer anoFabricacao,
        Integer anoModelo,
        String cor,
        Integer quilometragem,
        Combustivel combustivel,
        Cambio cambio,
        String placa,
        String chassi,
        String renavam,
        BigDecimal preco,
        String descricao
) {

    public Veiculo toEntity() {
        Veiculo veiculo = new Veiculo();
        veiculo.setMarca(marca);
        veiculo.setModelo(modelo);
        veiculo.setVersao(versao);
        veiculo.setAnoFabricacao(anoFabricacao);
        veiculo.setAnoModelo(anoModelo);
        veiculo.setCor(cor);
        veiculo.setQuilometragem(quilometragem);
        veiculo.setCombustivel(combustivel);
        veiculo.setCambio(cambio);
        veiculo.setPlaca(placa);
        veiculo.setChassi(chassi);
        veiculo.setRenavam(renavam);
        veiculo.setPreco(preco);
        veiculo.setDescricao(descricao);
        return veiculo;
    }
}