/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Model.Desenvolvedor;
import Model.GerenteDeProjeto;
import Model.Membro;
import Model.Projeto;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class MembroDAO {

    private final Connection connection;   

    public MembroDAO(Connection connection) {
        this.connection = connection;
    }
    
    public void insert(Membro membro) throws SQLException{
        String sql = "insert into membros(nome, cargo, email, telefone) values (?, ?, ?, ?);";
        PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, membro.getNome());
        stmt.setString(2, membro.getCargo());
        stmt.setString(3, membro.getEmail());
        stmt.setString(4, membro.getTelefone());
        stmt.executeUpdate();

        ResultSet generatedKeys = stmt.getGeneratedKeys();
        if (generatedKeys.next()) {
            int idGerado = generatedKeys.getInt(1);
            membro.setId(idGerado);
        }
    }
    
    public void insert(int  membroid, String linguagem) throws SQLException{
        
        String sql = "insert into desenvolvedores(membroid, tecnologia) values (?, ?);";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, membroid);
        stmt.setString(2, linguagem);
        stmt.execute();
        connection.close();
    }
    
    public void insert(int membroid, int projetoId) throws SQLException{
        String sql = "insert into gerentes(membroid, projetoid) values (?, ?);";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, membroid);
        stmt.setInt(2, projetoId);
        stmt.execute();
        connection.close();
    }
    
     public ArrayList<Membro> select() throws SQLException {
        String sql = "SELECT * FROM membros;";
        PreparedStatement stmt = connection.prepareStatement(sql);

        ResultSet resultSet = stmt.executeQuery();

        ArrayList<Membro> membros = new ArrayList<>();

        while (resultSet.next()) {
            Membro membro = new Membro(
                resultSet.getInt("id"),
                resultSet.getString("nome"),
                resultSet.getString("cargo"),
                resultSet.getString("email"),
                resultSet.getString("telefone")
            );
            membros.add(membro);
        }

        resultSet.close();
        stmt.close();

        return membros;
    }
    
     public void delete(Membro membro) throws SQLException{
        String sql = "delete from membros where id = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        
        stmt.setInt(1, membro.getId());
        stmt.execute();
    }
     
    public void update(Membro membro) throws SQLException{
        String sql = "update membros set nome = ?, cargo = ?, email = ?, telefone = ? where id = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        
        stmt.setString(1, membro.getNome());
        stmt.setString(2, membro.getCargo());
        stmt.setString(3, membro.getEmail());
        stmt.setString(4, membro.getTelefone());
        stmt.setInt(5, membro.getId());
        stmt.execute();
    }
}
