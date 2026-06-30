package com.example.exCrud.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter //cria os setters da minha aplicacao
@Getter // cria os getters da minha aplicacao

//isso define que ESSA class vai virar uma tabela na db, apenas as class que tiverem essa anotation, vai ser criada como table na db
@Entity

//isso define qual db que essa tabela (class) vai ser criada
@Table(name = "project_exemplo_crud")

    public class CrudModel {

        @Id //define que o ID é uma primary key, ou seja, nenhum valor no campo ID podera ser igual
        @GeneratedValue(strategy = GenerationType.IDENTITY) // toda vez que uma linha nova entrar, o banco soma +1 no ID automaticamente, gracas a essa linha

        //criara a tabela ID na db
        private int id;


        //tabelas da db
        private String nome;
        private String email;
        private int idade;
}
