package com.examplo.demo.models;

public class UserModel {
    private final String nome;
    private final String email;

    public UserModel(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
    
}
