package service;

import enums.StudentSortColumn;
import model.Student;

import java.util.List;

public interface StudentInterface {
    boolean addStudent(Student s);
    List<Student> getList();
    Student searchById(int id);
    List<Student> searchByName(String name);
    Student checkStudent(String name,int id);
    boolean updateStudent(Student s);
    boolean deleteStudent(int id);
    boolean deleteStudentByName(String name);
    List<Student> sortBy(StudentSortColumn column,String sortAs);
    StudentSortColumn validationColumn(String column);
}
