/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import Model.Projeto;
import java.sql.*;
import java.util.ArrayList;

public class ProjetoDAO {
    
    private final Connection connection;

    public ProjetoDAO(Connection connection) {
        this.connection = connection;
    }
    
    public void insert(Projeto projeto) throws SQLException{
        String sql = "insert into projetos(nome, descricao, datainicio, datafim) values (?, ?, ?, ?);";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, projeto.getNome());
        stmt.setString(2, projeto.getDescricao());
        stmt.setDate(3, new java.sql.Date(projeto.getDataInicio().getTime()));
        stmt.setDate(4, new java.sql.Date(projeto.getDataFim().getTime()));
        stmt.execute();
        connection.close();
    }
    
    public ArrayList<Projeto> select() throws SQLException {
    String sql = "SELECT * FROM projetos;";
    PreparedStatement stmt = connection.prepareStatement(sql);

    ResultSet resultSet = stmt.executeQuery();

    ArrayList<Projeto> projetos = new ArrayList<>();

    while (resultSet.next()) {
        Projeto projeto = new Projeto(
            resultSet.getInt("id"),
            resultSet.getString("nome"),
            resultSet.getString("descricao"),
            resultSet.getDate("datainicio"),
            resultSet.getDate("datafim")
        );
        projetos.add(projeto);
    }

    resultSet.close();
    stmt.close();

    return projetos;
}
    public void delete(Projeto projeto) throws SQLException{
        String sql = "delete from projetos where id = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        
        stmt.setInt(1, projeto.getId());
        stmt.execute();
    }
    
    public void update(Projeto projeto) throws SQLException{
        String sql = "update projetos set nome = ?, descricao = ?, datainicio = ?, datafim = ? where id = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        
        stmt.setString(1, projeto.getNome());
        stmt.setString(2, projeto.getDescricao());
        stmt.setDate(3, new java.sql.Date(projeto.getDataInicio().getTime()));
        stmt.setDate(4, new java.sql.Date(projeto.getDataFim().getTime()));
        stmt.setInt(5, projeto.getId());
        stmt.execute();
    }
}
