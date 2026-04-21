/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ADS
 */
public class Cliente {
  private int id;
  private String nome;
  private String contato;
  private String email;
  private Date dataCadastro;

    public Cliente(int id, String nome, String contato, String email, String dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.contato = contato;
        this.email = email;
        try{
            this.dataCadastro = new SimpleDateFormat("dd/MM/yyyy").parse(dataCadastro);
        } catch (ParseException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Cliente(String nome, String contato, String email, String dataCadastro) {
        this.nome = nome;
        this.contato = contato;
        this.email = email;
        try{
            this.dataCadastro = new SimpleDateFormat("dd/MM/yyyy").parse(dataCadastro);
        } catch (ParseException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    
}
