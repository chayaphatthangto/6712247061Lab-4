package com.example.a6712247061lab_4;

import java.util.List;

public class ChecklistUser extends User{
    private List<String> BirthDay;
    //getter method
    private List<String> getBirthDay() {
        return BirthDay;
    }
    //setter method
    private void setBirthDay(List<String> newBirthDay) {
        this.BirthDay = newBirthDay;
    }
    //method
    @Override
    public String getSummary() {
        return Name+":("+BirthDay+")";
    }
}
