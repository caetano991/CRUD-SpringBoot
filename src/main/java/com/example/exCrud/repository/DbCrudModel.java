package com.example.exCrud.repository;

import com.example.exCrud.model.CrudModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DbCrudModel extends JpaRepository<CrudModel, Integer> {
    /*
        A anotacao @Repository cuida de TUDO que é comunicacao com a db, e no maioria das vezes eu nem preciso escrever
        codigo nele, pois como minha class que esta cuidando das coisas de db (DbCrudModel) extende o JpaRepository
        essa class (esse repository Jpa) ja vem com metodos nativos internos nn visiveis para o DEV

        EX:

        crudService.save(dados) -> Executa o INSERT ou UPDATE.
        crudService.findById(id) -> Executa o SELECT * FROM ... WHERE id = ?.
        crudService. findAll() -> Executa o SELECT * FROM ... (traz a lista de todos).
        crudService.deleteById(id) -> Executa o DELETE FROM ... WHERE id = ?.
    */
}
