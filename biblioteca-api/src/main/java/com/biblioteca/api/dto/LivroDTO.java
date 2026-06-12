package com.biblioteca.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LivroDTO {

    private Long id;

    @NotBlank(message = "O título é obrigatório")
    private String titulo;

    @NotBlank(message = "O ISBN é obrigatório")
    private String isbn;

    private Integer anoPublicacao;

    @NotEmpty(message = "A lista de IDs de autores é obrigatória")
    private List<Long> autoresIds;

    @NotNull(message = "O ID da categoria é obrigatório")
    private Long categoriaId;

    private String nomeCategoria;
}