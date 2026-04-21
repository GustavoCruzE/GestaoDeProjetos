/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.sql.*;
import Model.Projeto;
import View.CadastroProjetos;
import dao.ProjetoDAO;
import dao.Conexao;
import java.awt.Color;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class CadastroProjetosController {
    private CadastroProjetos view;

    public CadastroProjetosController(CadastroProjetos view) {
        this.view = view;
    }
    
    public void cadastrarProjeto(){
        Projeto projeto = new Projeto(view.getCampoNome().getText(), view.getCampoDesc().getText(), view.getCampoDataInicio().getText(), view.getCampoDataFim().getText());
        
        try {
            if (projeto.getDataInicio().compareTo(projeto.getDataFim()) > 0){
                view.getLblSalvo().setForeground(Color.red);
                view.getLblSalvo().setText("A data inicial não pode ser maior que a data final");
            }else{
                Connection conexao = new Conexao().getConnection();
                ProjetoDAO projetoDao = new ProjetoDAO(conexao);
                projetoDao.insert(projeto);
                view.getLblSalvo().setForeground(Color.black);
                view.getLblSalvo().setText("Cadastro realizado com sucesso!");
            }
        } catch (SQLException ex) {
            view.getLblSalvo().setForeground(Color.red);
            view.getLblSalvo().setText("Erro ao cadastrar!");
            Logger.getLogger(CadastroProjetosController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
