package com.biblioteca.api.service;

import com.biblioteca.api.dto.AutorDTO;
import java.util.List;

public interface AutorService {

    AutorDTO criar(AutorDTO dto);

    AutorDTO buscarPorId(Long id);

    List<AutorDTO> listarTodos();

    AutorDTO atualizar(Long id, AutorDTO dto);

    void deletar(Long id);

}
