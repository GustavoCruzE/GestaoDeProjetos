/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ADS
 */
public class GerenteDeProjeto extends Membro{
    private int id;
    private int projetoId;

    public GerenteDeProjeto(int id, String nome, String cargo, String email, String telefone, int projetoId) {
        super(id, nome, cargo, email, telefone);
        this.id = id;
        this.projetoId = projetoId;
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
    
}
