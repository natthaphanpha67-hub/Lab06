package com.example.lab3;

import java.util.List;

public class ChecklistNote extends Note {
    //Attribute
    private List<String> itemList;

    //getter method
    public List<String> getItemList() {
        return itemList;
    }

    //setter method
    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }

    //method
    @Override
    public String display() {
//        System.out.println(getTitle() + ":");
//        System.out.println(itemList);
//        System.out.println("Date: " + getCreatedDate());
        return getTitle() + ":";
    }
}