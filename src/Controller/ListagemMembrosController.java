/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Membro;
import Model.Projeto;
import View.ListagemMembros;
import View.ListagemProjetos;
import dao.Conexao;
import dao.MembroDAO;
import dao.ProjetoDAO;
import java.sql.Connection;
import java.sql.SQLException;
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
public class ListagemMembrosController {
    private ListagemMembros view;

    public ListagemMembrosController(ListagemMembros view) {
        this.view = view;
    }
    
    public void carregarTabela(){
        DefaultTableModel modelo = (DefaultTableModel) view.getTabela().getModel();
        modelo.setNumRows(0);
        
       
        try {
            Connection conexao = new Conexao().getConnection();
            MembroDAO membroDao = new MembroDAO(conexao);
        
        ArrayList<Membro> membros = membroDao.select();
        
        for (Membro membro : membros) {
            modelo.addRow(new Object[]{
                membro.getId(),
                membro.getNome(),
                membro.getCargo(),
                membro.getEmail(),
                membro.getTelefone()
            });
        }
        conexao.close();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemProjetos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void excluirDado(){
        try {
            Connection conexao = new Conexao().getConnection();
             MembroDAO membroDao = new MembroDAO(conexao);
            
            int index = view.getTabela().getSelectedRow();
            Membro membro = membroDao.select().get(index);
            membroDao.delete(membro);
            carregarTabela();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemProjetos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

   public void editarDado() {
        try {
            Connection conexao = new Conexao().getConnection();
            MembroDAO membroDao = new MembroDAO(conexao);
            
            int index = view.getTabela().getSelectedRow();
            Membro membro = membroDao.select().get(index);
            int membroId = membro.getId();
            
            String membroNome = JOptionPane.showInputDialog(null,"Digite o novo nome do membro: " );
            if (membroNome == null || membroNome.equals("")){
                membroNome = membro.getNome();
            }
            
            String membroCargo = JOptionPane.showInputDialog(null,"Digite o novo cargo do membro: " );
            if (membroCargo == null || membroCargo.equals("")){
                membroCargo = membro.getCargo();
            }
            
            String membroEmail = JOptionPane.showInputDialog(null,"Digite o novo email do membro: " );
            if (membroEmail == null || membroEmail.trim().equals("")) {
                membroEmail = membro.getEmail();
            }
            
            String membroTelefone = JOptionPane.showInputDialog(null,"Digite a novo telefone do membro: " );
            if (membroTelefone == null || membroTelefone.trim().equals("")) {
                membroTelefone = membro.getTelefone();
            }
            Membro novoMembro = new Membro(membroId, membroNome, membroCargo, membroEmail, membroTelefone);
            
            membroDao.update(novoMembro);
            carregarTabela();
        } catch (SQLException ex) {
            Logger.getLogger(ListagemProjetos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
}
