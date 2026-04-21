package Controller;

import Model.Projeto;
import View.ListagemProjetos;
import dao.Conexao;
import dao.ProjetoDAO;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class ListagemProjetosController {
    private ListagemProjetos view;

    public ListagemProjetosController(ListagemProjetos view) {
        this.view = view;
    }
    
    public void excluirDado(){
        try {
            Connection conexao = new Conexao().getConnection();
            ProjetoDAO projetoDao = new ProjetoDAO(conexao);
            
            int index = view.getTabela().getSelectedRow();
            Projeto projeto = projetoDao.select().get(index);
            projetoDao.delete(projeto);
            carregarTabela();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemProjetos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void carregarTabela(){
        DefaultTableModel modelo = (DefaultTableModel) view.getTabela().getModel();
        modelo.setNumRows(0);
        
       
        try {
            Connection conexao = new Conexao().getConnection();
            ProjetoDAO projetoDao = new ProjetoDAO(conexao);
        
        ArrayList<Projeto> projetos = projetoDao.select();
        
        for (Projeto projeto : projetos) {
            modelo.addRow(new Object[]{
                projeto.getId(),
                projeto.getNome(),
                projeto.getDescricao(),
                projeto.getDataInicio(),
                projeto.getDataFim()
            });
        }
        conexao.close();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemProjetos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void editarDado() {
        try {
            Connection conexao = new Conexao().getConnection();
            ProjetoDAO projetoDao = new ProjetoDAO(conexao);
            
            int index = view.getTabela().getSelectedRow();
            Projeto projeto = projetoDao.select().get(index);
            int projetoId = projeto.getId();
            
            String projetoNome = JOptionPane.showInputDialog(null,"Digite o novo nome do projeto: " );
            if (projetoNome == null || projetoNome.equals("")){
                projetoNome = projeto.getNome();
            }
            
            String projetoDesc = JOptionPane.showInputDialog(null,"Digite a nova descrição do projeto: " );
            if (projetoDesc == null || projetoDesc.equals("")){
                projetoDesc = projeto.getDescricao();
            }
            
            String projetoDataInicio = JOptionPane.showInputDialog(null,"Digite a nova data de início do projeto: " );
            if (projetoDataInicio == null || projetoDataInicio.trim().equals("")) {
                projetoDataInicio = new SimpleDateFormat("dd-MM-yyyy").format(projeto.getDataInicio());
            }
            
            String projetoDataFim = JOptionPane.showInputDialog(null,"Digite a nova data do projeto: " );
            if (projetoDataFim == null || projetoDataFim.trim().equals("")) {
                projetoDataFim = new SimpleDateFormat("dd-MM-yyyy").format(projeto.getDataFim());
            }
            Projeto novoProjeto = new Projeto(projetoId, projetoNome, projetoDesc, projetoDataInicio, projetoDataFim);
            
            projetoDao.update(novoProjeto);
            carregarTabela();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemProjetos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
