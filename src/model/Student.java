package model;

import java.time.LocalDateTime;

public class Student extends Person{
    private double score;
    public Student(String name,String gender,int age, String phone, String gmail,LocalDateTime createdDate,LocalDateTime updatedDate, double score){
        super(name,gender,age,phone,gmail,createdDate,updatedDate);
        this.score = score;
    }
    public Student(int id,String name,String gender,int age, String phone, String gmail,LocalDateTime createdDate,LocalDateTime updatedDate, double score){
        super(id,name,gender,age,phone,gmail,createdDate,updatedDate);
        this.score = score;
    }
//    public Student(int id,String name,String gender,int age, String phone, String gmail,LocalDateTime createdDate, double score){
//        super(id,name,gender,age,phone,gmail,createdDate);
//        this.score = score;
//    }
    public Student(String name,String gender,int age, String phone, String gmail,double score){
        super(name,gender,age,phone,gmail);
        this.score = score;
    }

    public double getScore(){
        return score;
    }
}
