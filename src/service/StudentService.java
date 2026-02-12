package service;

import enums.StudentSortColumn;
import model.Student;
import repository.StudentRepository;

import java.util.List;

public class StudentService implements StudentInterface{
    StudentRepository repo = new StudentRepository();

    @Override
    public boolean addStudent(Student s){
        return repo.add(s);
    }

    @Override
    public boolean updateStudent(Student s){
        return repo.update(s);
    }

    @Override
    public boolean deleteStudent(int id){
        return repo.deleteById(id);
    }
    @Override
    public boolean deleteStudentByName(String name){
        return repo.deleteByName(name);
    }

    @Override
    public List<Student> sortBy(StudentSortColumn column, String sortAs){
        return repo.sortBy(column,sortAs);
    }

    @Override
    public StudentSortColumn validationColumn(String column){
        return repo.parseColumn(column);
    }

    @Override
    public List<Student> getList(){
       return repo.findList();
    }

    @Override
    public Student searchById(int id){
        return repo.searchById(id);
    }

    @Override
    public List<Student> searchByName(String name){
        return repo.searchByName(name);
    }

    @Override
    public Student checkStudent(String name,int id){
        for(Student s : searchByName(name)){
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }

}
