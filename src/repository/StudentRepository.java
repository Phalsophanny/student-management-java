package repository;

import enums.StudentSortColumn;
import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepository {


    public boolean add(Student s){
        String sql = "INSERT INTO student(name,gender,age,phone,gmail,createdDate,updatedDate,score) VALUE (?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection con = DBConnection.connectToDatabase();
            PreparedStatement ps = con.prepareStatement(sql);){

            ps.setString(1,s.getName());
            ps.setString(2,s.getGender());
            ps.setInt(3,s.getAge());
            ps.setString(4,s.getPhone());
            ps.setString(5,s.getGmail());
            ps.setObject(6, Timestamp.valueOf(LocalDateTime.now()));
            ps.setObject(7, s.getUpdatedDate());
            ps.setDouble(8,s.getScore());

            return ps.executeUpdate() > 0;

        }catch(Exception e){
            e.printStackTrace();
            return false;
        }

    }

    public boolean update(Student s){
        String sql = "UPDATE student SET name = ? , gender = ? , age = ? , phone = ? , gmail = ? , createdDate = ?, updatedDate = ? , score = ? where id = ?";

        try(Connection con = DBConnection.connectToDatabase();
            PreparedStatement ps = con.prepareStatement(sql);){

            ps.setString(1,s.getName());
            ps.setString(2,s.getGender());
            ps.setInt(3,s.getAge());
            ps.setString(4,s.getPhone());
            ps.setString(5,s.getGmail());
            ps.setObject(6,s.getCreatedDate());
            ps.setObject(7,Timestamp.valueOf(LocalDateTime.now()));
            ps.setDouble(8,s.getScore());
            ps.setInt(9,s.getId());

            return ps.executeUpdate() > 0;

        }catch(Exception e){
            e.printStackTrace();
            return false;
        }

    }

    public boolean deleteById(int id){
        String sql = "DELETE FROM student where id = ?";

        try(Connection con = DBConnection.connectToDatabase();
            PreparedStatement ps = con.prepareStatement(sql);
            ){
            ps.setInt(1,id);

            return ps.executeUpdate() > 0;

        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public List<Student> sortBy(StudentSortColumn column,String sortAs){

        List<Student> students = new ArrayList<>();

       sortAs = sortAs.trim().equalsIgnoreCase("desc") ? "desc" : "asc";

        String sql = "SELECT * FROM student ORDER BY "
                + column.getColumn() + " " + sortAs;

        System.out.println(column.getColumn());
        System.out.println(sortAs);

       try(Connection con = DBConnection.connectToDatabase();
           PreparedStatement ps = con.prepareStatement(sql);
           ResultSet rs = ps.executeQuery();
        ){

           while(rs.next()){
               Student student = new Student(
                       rs.getInt("id"),
                       rs.getString("name"),
                       rs.getString("gender"),
                       rs.getInt("age"),
                       rs.getString("phone"),
                       rs.getString("gmail"),
                       rs.getTimestamp("createdDate").toLocalDateTime(),
                       rs.getTimestamp("updatedDate") != null ? rs.getTimestamp("updatedDate").toLocalDateTime() : null,
                       rs.getDouble("score")
               );
               students.add(student);
           }

       }catch(Exception e){
           e.printStackTrace();
           return null;
       }

        return students;
    }

    public StudentSortColumn parseColumn(String column){
        if(column == null) return null;
        try{
            return StudentSortColumn.valueOf(column.trim().toUpperCase());

        }catch(IllegalArgumentException e){
            return null;
        }
    }

    public boolean deleteByName(String name){
        String sql = "DELETE FROM student where name Like ?";

        try(Connection con = DBConnection.connectToDatabase();
            PreparedStatement ps = con.prepareStatement(sql);
            ){
            ps.setString(1,name);

            return ps.executeUpdate() > 0;

        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }


    public Student searchById(int id){
        String sql = "SELECT * FROM STUDENT WHERE id = ? ";
        try(Connection con = DBConnection.connectToDatabase();
            PreparedStatement ps = con.prepareStatement(sql);
            ){
            ps.setInt(1 , id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                LocalDateTime createdDate = Optional.ofNullable(rs.getTimestamp("createdDate"))
                        .map(Timestamp::toLocalDateTime)
                                .orElse(null);

                LocalDateTime updatedDate = Optional.ofNullable(rs.getTimestamp("updatedDate"))
                                .map(Timestamp::toLocalDateTime)
                                        .orElse(null);

                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getInt("age"),
                        rs.getString("phone"),
                        rs.getString("gmail"),
                        createdDate,
                        updatedDate,
                        rs.getDouble("score")
                );
            }

        }catch(Exception e){
            e.printStackTrace();

        }
        return null;
    }

    public List<Student> searchByName(String name){
        List<Student> student = new ArrayList<>();

        String sql = "Select * from student where name Like ? ";

        try(Connection con = DBConnection.connectToDatabase();
         PreparedStatement ps = con.prepareStatement(sql);
         ){
            ps.setString(1,name);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){

                LocalDateTime createdDate = Optional.ofNullable(rs.getTimestamp("createdDate"))
                                .map(Timestamp::toLocalDateTime)
                                        .orElse(null);

                LocalDateTime updatedDate = Optional.ofNullable(rs.getTimestamp("updatedDate"))
                                .map(Timestamp::toLocalDateTime)
                                        .orElse(null);

                student.add(new Student(
                        rs.getInt("id"),
                        rs.getString("Name"),
                        rs.getString("gender"),
                        rs.getInt("age"),
                        rs.getString("phone"),
                        rs.getString("gmail"),
                        createdDate,
                        updatedDate,
                        rs.getDouble("score")
                ));
            }


        }catch(Exception e){
            e.printStackTrace();
        }

        return student;
    }

    public List<Student> findList(){
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student";
        try(Connection con = DBConnection.connectToDatabase();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ){

            while(rs.next()){
                LocalDateTime createdDate =
                        Optional.ofNullable(rs.getTimestamp("createdDate"))
                                .map(Timestamp::toLocalDateTime)
                                .orElse(null);

                LocalDateTime updatedDate =
                        Optional.ofNullable(rs.getTimestamp("updatedDate"))
                                .map(Timestamp::toLocalDateTime)
                                .orElse(null);

                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getInt("age"),
                        rs.getString("phone"),
                        rs.getString("gmail"),
                        createdDate,
                        updatedDate,
                        rs.getDouble("score")
                ));
            }

        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
        return students;
    }
}
