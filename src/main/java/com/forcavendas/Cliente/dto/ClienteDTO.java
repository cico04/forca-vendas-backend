package com.forcavendas.Cliente.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteDTO {

    private UUID cliente_id;
    private String nome_fantasia;
    private String cpf_cnpj;
}