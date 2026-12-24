package com.henriquelaet.laetmotors.veiculo;

import com.henriquelaet.laetmotors.veiculo.domain.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
}
