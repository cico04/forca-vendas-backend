package com.forcavendas.Cliente;

import com.forcavendas.Cliente.dto.ClienteDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    public List<ClienteDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(cliente -> ClienteDTO.builder()
                        .cliente_id(cliente.getCliente_id())
                        .nome_fantasia(cliente.getNome_fantasia())
                        .cpf_cnpj(cliente.getCpf_cnpj())
                        .build())
                .collect(Collectors.toList());
    }

    public ClienteDTO salvar(ClienteDTO dto) {
        Cliente cliente = Cliente.builder()
                .nome_fantasia(dto.getNome_fantasia())
                .cpf_cnpj(dto.getCpf_cnpj())
                .build();

        Cliente salvo = repository.save(cliente);

        return ClienteDTO.builder()
                .cliente_id(salvo.getCliente_id())
                .nome_fantasia(salvo.getNome_fantasia())
                .cpf_cnpj(salvo.getCpf_cnpj())
                .build();
    }
}