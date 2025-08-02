package com.example.a6712247061lab_4;

public abstract class Note {
    //Attribute
    protected String title;
    protected String createdDate;

//getter method
public String getTitle(){
    return title;
}
    public String getCreatedDate(){
        return createdDate;
    }

    //setter method
    public void setTitle(String inputTitle){
        this.title = inputTitle;
    }
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
    //Method
   abstract void display();

        //System.out..println(title":"+context":"("+createdDate+")");


}



