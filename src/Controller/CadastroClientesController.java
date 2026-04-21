/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Cliente;
import View.CadastroClientes;
import dao.ClienteDAO;
import dao.Conexao;
import java.awt.Color;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author User
 */
public class CadastroClientesController {
    private CadastroClientes view;

    public CadastroClientesController(CadastroClientes view) {
        this.view = view;
    }
    
    public void cadastrarCliente(){
         Cliente cliente = new Cliente(view.getCampoNome().getText(), view.getCampoContato().getText(), view.getCampoEmail().getText(), view.getCampoData().getText());
       
        try {
            Connection conexao = new Conexao().getConnection();
            ClienteDAO clienteDao = new ClienteDAO(conexao);
            clienteDao.insert(cliente);
            view.getLblSalvo().setForeground(Color.black);
            view.getLblSalvo().setText("Cadastro realizado com sucesso!");
        } catch (SQLException ex) {
            view.getLblSalvo().setForeground(Color.red);
            view.getLblSalvo().setText("Erro ao cadastrar!");
            Logger.getLogger(CadastroClientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
}
