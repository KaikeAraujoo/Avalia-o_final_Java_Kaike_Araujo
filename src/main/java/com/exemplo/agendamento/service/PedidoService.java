package com.exemplo.agendamento.service;

import com.exemplo.agendamento.model.Pedido;
import com.exemplo.agendamento.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public Pedido salvar(Pedido pedido) {
        repository.findByDataAndHorario(pedido.getData(), pedido.getHorario())
                .ifPresent(p -> { throw new RuntimeException("Horário já ocupado"); });
        pedido.setStatus("PENDENTE");
        return repository.save(pedido);
    }

    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    public Pedido atualizarStatus(Long id, String status) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus(status);
        return repository.save(pedido);
    }
}
