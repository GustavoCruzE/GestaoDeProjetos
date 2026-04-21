/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.CadastroClientes;
import View.CadastroMembros;
import View.CadastroProjetos;
import View.CadastroTarefas;
import View.ListagemMembros;
import View.ListagemProjetos;
import View.ListagemTarefas;
import View.Menu;
import View.Relatorios;

/**
 *
 * @author ADS
 */
public class MenuController {
    private final Menu view;

    public MenuController(Menu view) {
        this.view = view;
    }
    
    public void navegarParaCadastroClientes(){
        CadastroClientes cadastroClientes = new CadastroClientes();
        cadastroClientes.setVisible(true);
        
    }
    
    public void navegarParaCadastroMembros(){
        CadastroMembros cadastroMembros = new CadastroMembros();
        cadastroMembros.setVisible(true);
    }
    
    public void navegarParaCadastroProjetos(){
        CadastroProjetos cadastroProjetos = new CadastroProjetos();
        cadastroProjetos.setVisible(true);
    }
    
    public void navegarParaCadastroTarefas(){
        CadastroTarefas cadastroTarefas = new CadastroTarefas();
        cadastroTarefas.setVisible(true);
    }
    
    public void navegarParaListagemMembros(){
        ListagemMembros listagemMembros = new ListagemMembros();
        listagemMembros.setVisible(true);
    }
    
    public void navegarParaListagemProjetos(){
        ListagemProjetos listagemProjetos = new ListagemProjetos();
        listagemProjetos.setVisible(true);
    }
    
    public void navegarParaListagemTarefas(){
        ListagemTarefas listagemTarefas = new ListagemTarefas();
        listagemTarefas.setVisible(true);
    }
    
    public void navegarParaRelatorios(){
        Relatorios relatorios = new Relatorios();
        relatorios.setVisible(true);
    }
}
