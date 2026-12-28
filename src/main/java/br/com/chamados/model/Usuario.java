package br.com.chamados.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Usuario {
    private long solicitante_id;
    private String name;
    private String email;

    public Usuario() {

    }

    public long getId() {
        return solicitante_id;
    }

    public void setId(long solicitante_id) {
        this.solicitante_id = solicitante_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Usuario (long id, String name, String email){
        this.solicitante_id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + solicitante_id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}