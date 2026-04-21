/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Model.Cliente;
import java.sql.*;

public class ClienteDAO {
    
    private final Connection connection;

    public ClienteDAO(Connection connection) {
        this.connection = connection;
    }
    
    public void insert(Cliente cliente) throws SQLException{
        String sql = "insert into clientes(nome, contato, email, datacadastro) values (?, ?, ?, ?);";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, cliente.getNome());
        stmt.setString(2, cliente.getContato());
        stmt.setString(3, cliente.getEmail());
        stmt.setDate(4, new java.sql.Date(cliente.getDataCadastro().getTime()));
        stmt.execute();
        connection.close();  
    }
    
}
