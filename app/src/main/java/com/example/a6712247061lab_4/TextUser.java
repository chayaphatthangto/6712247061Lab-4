package com.example.a6712247061lab_4;

public class TextUser extends User {
    //Attribute
    private String textName;
    //getter method
    public String getTextName() {
        return Name;
    }
    //setter method
    public void setTextName(String newName) {
        this.textName = newName;
    }
    //Method
    public String getSummary(){
        return Name+":("+Birthday+")";
    }
}
