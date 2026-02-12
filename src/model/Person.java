package model;

import java.time.LocalDateTime;

public class Person {
    private int id;
    private String name;
    private String gender;
    private int age;
    private String phone;
    private String gmail;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    public Person(String name,String gender,int age, String phone, String gmail,LocalDateTime createdDate,LocalDateTime updatedDate){
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
        this.gmail = gmail;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;

    }

    public Person(int id,String name,String gender,int age, String phone, String gmail,LocalDateTime createdDate,LocalDateTime updatedDate){
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
        this.gmail = gmail;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }
//    public Person(int id,String name,String gender,int age, String phone, String gmail,LocalDateTime createdDate){
//        this.id = id;
//        this.name = name;
//        this.gender = gender;
//        this.age = age;
//        this.phone = phone;
//        this.gmail = gmail;
//        this.createdDate = createdDate;
//    }

    public Person(String name,String gender,int age, String phone, String gmail){
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
        this.gmail = gmail;
    }


    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getGender(){
        return gender;
    }

    public int getAge(){
        return age;
    }

    public String getPhone(){
        return phone;
    }
    public String getGmail(){
        return gmail;
    }

    public LocalDateTime getCreatedDate(){
        return createdDate;
    }

    public LocalDateTime getUpdatedDate(){
        return updatedDate;
    }

    @Override
    public String toString(){
        return id + "\t"+ name + "\t" + gender  + "\t" + age   + "\t" + phone   + "\t" + gmail   + "\t" + createdDate   + "\t" + updatedDate;
    }

}
