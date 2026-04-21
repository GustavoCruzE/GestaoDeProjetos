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
public class Tarefa {
    private int id;
    private int projetoId;
    private String descricao;
    private String status;
    private Date dataConclusao;

    public Tarefa(int id, int projetoId, String descricao, String status, Date dataConclusao) {
        this.id = id;
        this.projetoId = projetoId;
        this.descricao = descricao;
        this.status = status;
        this.dataConclusao = dataConclusao;
    }
    
    public Tarefa(int projetoId, String descricao, String status, String dataConclusao) {
        this.projetoId = projetoId;
        this.descricao = descricao;
        this.status = status;
        try {
            this.dataConclusao = new SimpleDateFormat("dd/MM/yyyy").parse(dataConclusao);
        } catch (ParseException ex) {
            Logger.getLogger(Tarefa.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public Tarefa(int id, int projetoId, String descricao, String status, String dataConclusao) {
        this.id = id;
        this.projetoId = projetoId;
        this.descricao = descricao;
        this.status = status;
        try {
            this.dataConclusao = new SimpleDateFormat("dd/MM/yyyy").parse(dataConclusao);
        } catch (ParseException ex) {
            Logger.getLogger(Tarefa.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProjetoId() {
        return projetoId;
    }

    public void setProjetoId(int projetoId) {
        this.projetoId = projetoId;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(Date dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
}
