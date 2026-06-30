# 🚀 Projeto CRUD com Spring Boot & Thymeleaf

Este é um projeto de estudos desenvolvido para fixar os conceitos fundamentais do ecossistema **Spring Boot**, **Spring Data JPA (Hibernate)** e **Thymeleaf**. O objetivo principal foi construir uma aplicação web completa (CRUD) focada em entender o fluxo de dados entre o front-end e o banco de dados.

---

## 🧠 Aprendizados e Conceitos Absorvidos

Durante o desenvolvimento deste projeto, foram dominados os seguintes conceitos de arquitetura web e desenvolvimento Java:

### 1. Arquitetura em Camadas (MVC)
A aplicação foi dividida seguindo boas práticas de mercado para garantir a separação de responsabilidades:
* **Model (`CrudModel`):** Funciona como a "forma de bolo", definindo como os dados (ID, Nome, Email, Idade) são estruturados na memória e mapeados para o banco.
* **Repository (`DbCrudModel`):** O canal de comunicação direto com o banco de dados. Graças ao `JpaRepository`, os comandos SQL básicos são gerados automaticamente sem necessidade de lógica Java manual.
* **Service (`CrudService`):** O "cérebro" da aplicação, onde ficam isoladas as regras de negócio e validações antes de enviar os dados para persistência.
* **Controller (`CrudController`):** O intermediário que recebe as requisições da web, decide qual lógica do Service chamar e qual página HTML exibir.

### 2. O Papel do Hibernate (ORM)
Entendido na prática como o **Hibernate** atua como um tradutor inteligente entre o mundo orientado a objetos do Java e o mundo relacional do MySQL, eliminando a necessidade de escrever queries SQL gigantescas na mão.

### 3. Ciclo de Vida do `Model` e Escopo de Requisição (Request Scope)
Compreendido como o Spring gerencia a comunicação com o front-end:
1. Uma requisição nasce no clique do usuário.
2. O Spring cria internamente um objeto `Model` (uma "sacola" temporária).
3. O Controller preenche essa sacola usando o método `.addAttribute()`.
4. O Thymeleaf processa o HTML com os dados da sacola e entrega ao navegador.
5. A requisição acaba e o objeto `Model` é destruído da memória, seguindo o padrão *Stateless* da web.

### 4. Boas Práticas: Padrão PRG (Post-Redirect-Get)
Implementado o uso de `return "redirect:/";` em rotas de modificação (`POST`). Isso força o navegador a mudar de página após salvar ou deletar, impedindo que o usuário envie dados duplicados ao atualizar a tela (F5).

---

## 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot 3.x**
    * Spring Web (Mapeamento de rotas GET e POST)
    * Spring Data JPA (Persistência e comunicação ORM)
* **Thymeleaf** (Motor de renderização HTML dinâmico)
* **MySQL** (Banco de dados relacional)
* **IntelliJ IDEA** (IDE)

---

## 🏁 Rotas e Fluxo do CRUD

O ciclo completo do CRUD foi fechado através das seguintes rotas mapeadas no Controller:

| Operação | Método HTTP | Rota | Descrição |
| :--- | :--- | :--- | :--- |
| **C**reate | `POST` | `/salvar` | Recebe os dados do formulário via `@RequestParam` e salva no banco. Redireciona para `/`. |
| **R**ead (Todos) | `GET` | `/` | Busca todos os registros usando `List<CrudModel>` e renderiza no `index.html` com `th:each`. |
| **R**ead (Único) | `GET` | `/readRegister/{id}` | Captura o ID da URL via `@PathVariable` e exibe os detalhes do usuário específico. |
| **U**pdate | `POST` | `/editar/{id}` | Recebe os dados alterados. O Hibernate executa o `UPDATE` automaticamente porque o ID já existe. |
| **D**elete | `GET` | `/deletar/{id}` | Remove o registro correspondente ao ID usando `.deleteById()` do JPA. |

---

## 💻 Como Rodar o Projeto Localmente

1. **Clonar o repositório:**
   ```bash
   git clone [https://github.com/SEU_USUARIO/NOME_DO_REPOSITORIO.git](https://github.com/SEU_USUARIO/NOME_DO_REPOSITORIO.git)
Configurar o Banco de Dados:
Abra o seu MySQL Workbench e crie o schema:

SQL
CREATE DATABASE project_exemplo_crud;
Ajustar as credenciais:
Se necessário, altere o usuário e senha do banco no arquivo src/main/resources/application.properties.

Rodar a aplicação:
Execute a classe ExCrudApplication.java através da sua IDE ou via terminal com Maven.

Acessar no navegador:
Abra http://localhost:8080
