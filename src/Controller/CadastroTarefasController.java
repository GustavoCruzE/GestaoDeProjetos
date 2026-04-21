/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.sql.*;
import Model.Tarefa;
import View.CadastroTarefas;
import dao.TarefaDAO;
import dao.Conexao;
import java.awt.Color;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class CadastroTarefasController {
    private CadastroTarefas view;

    public CadastroTarefasController(CadastroTarefas view) {
        this.view = view;
    }
    
    public void cadastrarTarefa(){
        Tarefa tarefa = new Tarefa(Integer.parseInt(view.getCampoProjetoId().getText()), view.getCampoDesc().getText(), view.getCampoStatus().getText(), view.getCampoDataConclusao().getText());
        
        try {
            Connection conexao = new Conexao().getConnection();
            TarefaDAO tarefaDao = new TarefaDAO(conexao);
            tarefaDao.insert(tarefa);
            view.getLblSalvo().setForeground(Color.black);
            view.getLblSalvo().setText("Cadastro realizado com sucesso!");
            
        } catch (SQLException ex) {
            view.getLblSalvo().setForeground(Color.red);
            view.getLblSalvo().setText("Erro ao cadastrar!");
            Logger.getLogger(CadastroTarefasController.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
}
