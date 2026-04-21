/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.sql.*;
import Model.Tarefa;
import View.ListagemTarefas;
import dao.Conexao;
import dao.TarefaDAO;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class ListagemTarefasController {
    private ListagemTarefas view;

    public ListagemTarefasController(ListagemTarefas view) {
        this.view = view;
    }
    
    public void carregarTabela(){
        DefaultTableModel modelo = (DefaultTableModel) view.getTabela().getModel();
        modelo.setNumRows(0);
        
       
        try {
            Connection conexao = new Conexao().getConnection();
            TarefaDAO tarefaDao = new TarefaDAO(conexao);
        
        ArrayList<Tarefa> tarefas = tarefaDao.select();
        
        for (Tarefa tarefa : tarefas) {
            modelo.addRow(new Object[]{
                tarefa.getId(),
                tarefa.getProjetoId(),
                tarefa.getDescricao(),
                tarefa.getStatus(),
                tarefa.getDataConclusao()
            });
        }
        conexao.close();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemTarefas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
     public void excluirDado(){
        try {
            Connection conexao = new Conexao().getConnection();
            TarefaDAO tarefaDao = new TarefaDAO(conexao);
            
            int index = view.getTabela().getSelectedRow();
            Tarefa tarefa = tarefaDao.select().get(index);
            tarefaDao.delete(tarefa);
            carregarTabela();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemTarefas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
     
     public void editarDado() throws ParseException {
        try {
            Connection conexao = new Conexao().getConnection();
            TarefaDAO tarefaDao = new TarefaDAO(conexao);
            
            int tarefaProjetoId;
            int index = view.getTabela().getSelectedRow();
            Tarefa tarefa = tarefaDao.select().get(index);
            int tarefaId = tarefa.getId();
            
            String input = JOptionPane.showInputDialog(null,"Digite o id do novo projeto: " );
            if (input == null || input.equals("")){
                tarefaProjetoId = tarefa.getProjetoId();
            }else {
                tarefaProjetoId = Integer.parseInt(input);
            }
            
            String tarefaDesc = JOptionPane.showInputDialog(null,"Digite a nova descrição da tarefa: " );
            if (tarefaDesc == null || tarefaDesc.equals("")){
                tarefaDesc = tarefa.getDescricao();
            }
            
            String tarefaStatus = JOptionPane.showInputDialog(null,"Digite o novo status da tarefa: " );
            if (tarefaStatus == null || tarefaStatus.trim().equals("")) {
                tarefaStatus = tarefa.getStatus();
            }
            
            String tarefaData= JOptionPane.showInputDialog(null, "Digite a nova data da tarefa: ");
            if (tarefaData == null || tarefaData.trim().equals("")) {
                tarefaData = new SimpleDateFormat("dd-MM-yyyy").format(tarefa.getDataConclusao());
            }
            
            Tarefa novaTarefa = new Tarefa(tarefaId, tarefaProjetoId, tarefaDesc, tarefaStatus, tarefaData);
            
            tarefaDao.update(novaTarefa);
            carregarTabela();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemTarefas.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
