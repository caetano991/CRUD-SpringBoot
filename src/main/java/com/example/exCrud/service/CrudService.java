package com.example.exCrud.service;

import com.example.exCrud.model.CrudModel;
import com.example.exCrud.repository.DbCrudModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrudService {

    @Autowired
    private DbCrudModel crudService;

    //defino que esse metodo só podera receber dados de CrudModel
    public void salvarDados(CrudModel dados) {
        //salva os dados na db automaticamente
        crudService.save(dados);
    }

    /*
        quando eu defino que o tipo de retorno de um metodo é uma class, o meu programa entende que quem chamou esse metodo
        vai receber um objeto completo da class que esta sendo usada como type

        EX: quando eu falo que esse meu metodo vai retornor um CrudModel, eu defino que quem chamou ele vai receber um objeto
        COMPLETO de CrudModel

        Como ele vai retornar o conjunto completo (ID + Nome + Email + Idade),
        o único tipo capaz de carregar tudo isso junto de uma vez é a sua classe CrudModel.

        Quando o banco de dados (MySQL) encontra o registro correspondente ao ID,
        o Hibernate entra em ação debaixo dos panos. Ele lê a linha da tabela do banco de dados e
        cria na memória do Java uma instância (um objeto) da classe CrudModel,
        preenchendo cada atributo dela automaticamente.

        Portanto, o metodo retorna um objeto preenchido baseado no molde da classe CrudModel.
    */

    //metodo para busca de algum registro pelo id
    public CrudModel buscarPorId(int id) {
        //ele vai até o meu repository, e la o prorpio repository faz a query
        return crudService.findById(id).orElse(null);
    }

    /*
        Ao escrever List<CrudModel>, você está dizendo ao compilador:
        "Isso é uma lista, mas ela não é uma lista de qualquer coisa.
        Ela é estritamente uma lista que só guarda objetos do tipo CrudModel".
    */
    public List<CrudModel> buscarAllRegister() {
        //retorna TODOS os dados
        return crudService.findAll();
    }

    public void atualizarDados(CrudModel dados) {
        // O .save() faz UPDATE automaticamente se o ID já existir no banco!
        crudService.save(dados);
    }

    public void deletarDados(int id) {
        crudService.deleteById(id);
    }
}
