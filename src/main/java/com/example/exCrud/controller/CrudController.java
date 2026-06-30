package com.example.exCrud.controller;

import com.example.exCrud.model.CrudModel;
import com.example.exCrud.service.CrudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CrudController {

    @Autowired
    private CrudService crudService;

    @GetMapping("/")
    public String indexProject(Model model ) {
        List<CrudModel> listRegister = crudService.buscarAllRegister();

        model.addAttribute("usuarios", listRegister);

        return "index";
    }

    @GetMapping("/create")
    public String viewCreate() {
        return "create";
    }

    //save the form on db
    @PostMapping("/salvar")
    public String postCriarForm(
            @RequestParam("nome") String nome,
            @RequestParam("email") String email,
            @RequestParam("idade") int idade
    ) {

        CrudModel dadosEmpacotados = new CrudModel();

        //dados enviados para o CrudModel
        // e la como eu tenho os getters e setters, o programa faz a propria injecao dos dados
        dadosEmpacotados.setNome(nome);
        dadosEmpacotados.setEmail(email);
        dadosEmpacotados.setIdade(idade);

        //aqui eu salvo os dados na db
        crudService.salvarDados(dadosEmpacotados);

        /*
            Se você apenas mudar o retorno para return "index";,
            o seu sistema vai funcionar e vai mostrar a tela inicial,
            mas ele vai fazer isso de um jeito perigoso, mantendo a requisição como POST na URL /salvar.
            Se o usuário atualizar a página (F5), o navegador vai tentar reenviar o formulário e vai cadastrar a mesma pessoa
             duas vezes no banco de dados!


             redirect:/ == Redirect-After-Post (Redirecionar Após o Post)


             Por que usar o "redirect:/" em vez de apenas "index"?
                Quando você usa return "redirect:/":

                Mudança de URL: O Spring salva os dados e limpa a requisição. Ele avisa o navegador:
                "Ei, já salvei! Agora mude a URL aí em cima para http://localhost:8080/ e faça um comando GET novo".

                Segurança contra duplicidade: A URL do navegador muda de /salvar de volta para /.
                Se o usuário der F5 agora, ele só vai recarregar a tela inicial limpa,
                sem o risco de inserir um registro duplicado no MySQL.

                Organização: Você reaproveita o metodo @GetMapping("/") que você já programou perfeitamente.
         */

        return "redirect:/";
    }

    //read a register unique for ID
    @GetMapping("/readRegister/{id}")
    public String readRegister(@PathVariable("id") int id, Model model) {

        //chama o service para buscar o registro pelo id atraves do metodo .buscarPorId
        CrudModel registroUnico = crudService.buscarPorId(id);

        //retorna o objeto encontrado na query para o html atraves do addAttribute, pelo atributo registro que contem os valores de "registroUnico"
        model.addAttribute("registro", registroUnico);

        return "read";
    }

    //ROUTES EDIT
    @GetMapping("/editar/{id}")
    public String viewEdit(@PathVariable("id") int id, Model model) {

        CrudModel usuarioAtual = crudService.buscarPorId(id);

        model.addAttribute("userAtualUnique", usuarioAtual);

        return "edit";
    }

    @PostMapping("/editar/{id}")
    public String atualizarDados(
        @PathVariable("id") int id, // Captura o ID da URL
        @RequestParam("nome") String nome,
        @RequestParam("email") String email,
        @RequestParam("idade") int idade
    ) {

        CrudModel dadosUpdate = new CrudModel();

        dadosUpdate.setId(id);
        dadosUpdate.setNome(nome);
        dadosUpdate.setEmail(email);
        dadosUpdate.setIdade(idade);

        crudService.atualizarDados(dadosUpdate);

        return "redirect:/";
    }

    @GetMapping("/deletar/{id}")
    public String deletarDado(@PathVariable("id") int id) {
        crudService.deletarDados(id);

        return "redirect:/";
    }

}
