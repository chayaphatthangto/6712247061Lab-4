package com.example.a6712247061lab_4;

public abstract class User {
    //Attribute
     String Name;
    String Birthday;

        //getter method
        public String getName(){
            return Name;
        }
        public String getBirthday(){
            return Birthday;
        }
        //setter method
        public void setName(String inputName){
            this.Name = inputName;
        }
        public void setBirthday(String inputBirthday){
            this.Birthday = inputBirthday;
        }
        //Method
        abstract public String getSummary();
        //System.out.println(name+":"+id":");
    }







