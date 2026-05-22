package com.senac.taskagile.taskagileback.application.DTO;

import com.senac.taskagile.taskagileback.domain.entities.Projeto;

public record ProjetoResponse(
        Long id,
        String nome,
        String prazo,
        String status
) {
    public ProjetoResponse(Projeto projeto) {
        this(
                projeto.getId(),
                projeto.getNome(),
                projeto.getPrazo(),
                projeto.getStatus().toString()
        );
    }
}
