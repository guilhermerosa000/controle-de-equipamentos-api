package com.guilherme.controleDeEquipamentos.repositories;

import com.guilherme.controleDeEquipamentos.models.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {

}
