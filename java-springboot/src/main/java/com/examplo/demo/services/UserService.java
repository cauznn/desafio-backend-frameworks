package com.examplo.demo.services;

import java.util.ArrayList;
import java.util.List;

import com.examplo.demo.models.UserModel;

public class UserService {

    public List<UserModel> listarUsuarios() {
        List<UserModel> usuarios = new ArrayList<>();
        usuarios.add(new UserModel("Cauã", "caua@gmail.com"));
        return usuarios;
    }
}
