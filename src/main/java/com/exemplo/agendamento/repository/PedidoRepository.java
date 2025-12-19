package com.exemplo.agendamento.repository;

import com.exemplo.agendamento.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    Optional<Pedido> findByDataAndHorario(LocalDate data, LocalTime horario);
}
