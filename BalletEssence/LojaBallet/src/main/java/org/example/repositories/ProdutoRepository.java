package org.example.repositories;

import org.example.models.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // Pronto! O JpaRepository já nos dá os métodos:
    // .save() (para salvar e editar)
    // .findAll() (para listar)
    // .findById() (para buscar um)
    // .deleteById() (para excluir)
}
