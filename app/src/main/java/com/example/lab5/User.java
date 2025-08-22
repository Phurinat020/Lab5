package com.example.lab5;

public class User {
    String nameUser;
    String idUser;

    public User(String nameUser, String idUser) {
        this.nameUser = nameUser;
        this.idUser = idUser;
    }

    //getter
    public String getNameUser() {
        return nameUser;
    }

    public void setNameUser(String nameUser) {
        this.nameUser = nameUser;
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

}
