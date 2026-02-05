package com.example.studentFormApi;

public class FanBoyModel {
    private String name;
    private String email;
    private String phno;

    public FanBoyModel(){}

    public FanBoyModel(String name , String email , String phno){
        this.name = name;
        this.email = email;
        this.phno = phno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhno() {
        return phno;
    }

    public void setphno(String phno) {
        this.phno = phno;
    }
}

