package com.example.lab3;

import java.util.Date;

import java.util.Date;

public abstract class Note {
    //Attibute
    protected String title;
    protected Date createdDate;

    //getter method
    public String getTitle(){
        return title;
    }
    public Date getCreatedDate(){
        return createdDate;
    }

    //setter method
    public void setTitle(String title){
        this.title = title;
    }
    public void setCreatedDate(Date createdDate){
        this.createdDate = createdDate;
    }

    //Change signature
    //Method
    public abstract String display();

}