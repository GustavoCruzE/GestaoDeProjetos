/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ADS
 */
public class Desenvolvedor extends Membro{
    private int id;
    private String tecnologia;

    public Desenvolvedor(int id, String nome, String cargo, String email, String telefone, String tecnologia) {
        super(id, nome, cargo, email, telefone);
        this.id = id;
        this.tecnologia = tecnologia;
    }

    public Desenvolvedor(String tecnologia, String nome, String cargo, String email, String telefone) {
        super(nome, cargo, email, telefone);
        this.tecnologia = tecnologia;
    }
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(String tecnologia) {
        this.tecnologia = tecnologia;
    }
}
