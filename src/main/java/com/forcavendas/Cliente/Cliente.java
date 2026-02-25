package com.forcavendas.Cliente;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID cliente_id;

    @Column(nullable = false)
    private String nome_fantasia;

    @Column(nullable = false, unique = true)
    private String cpf_cnpj; // CPF ou CNPJ
}