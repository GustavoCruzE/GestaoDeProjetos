/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Desenvolvedor;
import Model.Membro;
import View.CadastroMembros;
import dao.MembroDAO;
import dao.Conexao;
import java.awt.Color;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class CadastroMembrosController {
    private CadastroMembros view;

    public CadastroMembrosController(CadastroMembros view) {
        this.view = view;
    }
    
    public void cadastrarMembro(String cargo, String projetoId, String linguagem){
        Membro membro = new Membro(view.getCampoNome().getText(), cargo, view.getCampoEmail().getText(), view.getCampoTelefone().getText());
        
        try {
            Connection conexao = new Conexao().getConnection();
            MembroDAO membroDao = new MembroDAO(conexao);
            membroDao.insert(membro);
            int membroId = membro.getId();
            
            if (cargo.equals("desenvolvedor")) {
            membroDao.insert(membroId, linguagem);
        }else if (cargo.equals("gerente")){
            membroDao.insert(membroId, Integer.parseInt(projetoId));
        }
            System.out.println("Membro inserido com ID: " + membroId);
            view.getLblSalvo().setForeground(Color.black);
            view.getLblSalvo().setText("Cadastro realizado com sucesso!");
        } catch (SQLException ex) {
            view.getLblSalvo().setForeground(Color.red);
            view.getLblSalvo().setText("Erro ao cadastrar!");
            Logger.getLogger(CadastroMembrosController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
   
}
