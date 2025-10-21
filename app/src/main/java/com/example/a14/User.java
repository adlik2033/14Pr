package com.example.a14;

import java.io.Serializable;

public class User implements Serializable {
    private String name;
    private int age;
    private String work;

    public User(String name, int age, String work){
        this.name = name;
        this.age = age;
        this.work = work;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getWork(){
        return work;
    }
    public void setWork(String work){
        this.work = work;
    }

}
