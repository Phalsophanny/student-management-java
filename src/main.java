import model.Student;
import service.StudentService;
import util.util;

import java.util.Scanner;

public class main {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        int option;

        do{
            util.showMenu();
            System.out.print("Please Choose One : ");
            option = sc.nextInt();

            switch(option){
                case 1:
                    while(true){
                        System.out.println("=================== New Student ====================");
                        System.out.print("Enter Name : ");
                        String name = sc.next();
                        System.out.print("Enter gender : ");
                        String gender = sc.next();
                        System.out.print("Enter Age : ");
                        int age = Integer.parseInt(sc.next());
                        System.out.print("Enter Phone : ");
                        String phone = sc.next();
                        System.out.print("Enter Email : ");
                        String email = sc.next();
                        System.out.print("Enter Score : ");
                        double score = sc.nextDouble();
                        if(service.addStudent(new Student(name,gender,age,phone,email,score))){
                            System.out.println("Success Created.");
                        }else{
                            System.out.println("Error Created.");
                        }
                        System.out.print("Add more (Yes/No) : ");
                        String answer = sc.next();
                        if(answer.trim().equalsIgnoreCase("y") || answer.trim().equalsIgnoreCase("yes")){
                            continue;
                        }else{
                            break;
                        }
                    }
                    break;
                case 2:
                    System.out.println("================= View ALl Student ===================");
                    if(service.getList() != null){
                        for(Student s: service.getList()){
                            System.out.println(s);
                        }
                    }else{
                        System.out.println("Student Empty!");
                    }
                    break;
                case 3:
                    System.out.println("============ Search Student ================");
                    System.out.print("Enter Student (ID/Name) : ");
                    if(sc.hasNextInt()){
                        int id = sc.nextInt();
                        if(service.searchById(id) != null){
                            System.out.println(service.searchById(id));
                        }else{
                            System.out.println("Student Not found !!!");
                        }

                    }else{
                        String name = sc.next();
                        if(service.searchByName(name) != null){
                            for(Student s: service.searchByName(name)){
                                System.out.println(s);
                            }
                        }else{
                            System.out.println("Student Empty!");
                        }
                    }
                    break;
                case 4 :
                    System.out.println("================ Update Student =======================");
                    System.out.print("Enter Student (ID/Name) : ");
                    if(sc.hasNextInt()){
                        int id = sc.nextInt();
                        if(service.searchById(id) != null){

                            System.out.println("=================== Update Student ====================");
                            System.out.print("Enter Name : ");
                            String name = sc.next();
                            System.out.print("Enter gender : ");
                            String gender = sc.next();
                            System.out.print("Enter Age : ");
                            int age = Integer.parseInt(sc.next());
                            System.out.print("Enter Phone : ");
                            String phone = sc.next();
                            System.out.print("Enter Email : ");
                            String email = sc.next();
                            System.out.print("Enter Score : ");
                            double score = sc.nextDouble();
                            if(service.updateStudent(new Student(id,name,gender,age,phone,email,service.searchById(id).getCreatedDate(), null, score))){
                                System.out.println("Success Updated.");
                            }else{
                                System.out.println("Error Updated.");
                            }
                        }else{
                            System.out.println("Student Not found !!!");
                        }

                    }else{
                        String name = sc.next();
                        if(service.searchByName(name) != null){

                            if(service.searchByName(name).size() > 1){
                                System.out.println(service.searchByName(name));
                                System.out.println("=================== Choose Student Id For Update =============================");
                                System.out.print("Enter Student ID : ");
                                int id = sc.nextInt();
                                if(service.checkStudent(name,id) != null){
                                    System.out.println("=================== Update Student ====================");
                                    System.out.print("Enter Name : ");
                                    String uname = sc.next();
                                    System.out.print("Enter gender : ");
                                    String gender = sc.next();
                                    System.out.print("Enter Age : ");
                                    int age = Integer.parseInt(sc.next());
                                    System.out.print("Enter Phone : ");
                                    String phone = sc.next();
                                    System.out.print("Enter Email : ");
                                    String email = sc.next();
                                    System.out.print("Enter Score : ");
                                    double score = sc.nextDouble();
                                    if(service.updateStudent(new Student(id,uname,gender,age,phone,email,service.searchById(id).getCreatedDate(), null, score))){
                                        System.out.println("Success Updated.");
                                    }else{
                                        System.out.println("Error Updated.");
                                    }

                                }else{
                                    System.out.println(name + " not found ID : " + id);
                                }

                            }else{
                                System.out.println("=================== Update Student ====================");
                                System.out.print("Enter Name : ");
                                String uname = sc.next();
                                System.out.print("Enter gender : ");
                                String gender = sc.next();
                                System.out.print("Enter Age : ");
                                int age = Integer.parseInt(sc.next());
                                System.out.print("Enter Phone : ");
                                String phone = sc.next();
                                System.out.print("Enter Email : ");
                                String email = sc.next();
                                System.out.print("Enter Score : ");
                                double score = sc.nextDouble();
                                if(service.updateStudent(new Student(service.searchByName(name).get(0).getId(),uname,gender,age,phone,email,service.searchById(service.searchByName(name).get(0).getId()).getCreatedDate(), null, score))){
                                    System.out.println("Success Updated.");
                                }else{
                                    System.out.println("Error Updated.");
                                }
                            }
                        }else{
                            System.out.println("Student Empty!");
                        }
                    }
                    break;
                case 5:
                    System.out.println("=========== Delete Student ==================");
                    System.out.print("Enter Student (ID/Name) : ");
                    if(sc.hasNextInt()){
                        int id = sc.nextInt();
                        if(service.searchById(id) != null){
                            if(service.deleteStudent(id)){
                                System.out.println("Success deleted.");
                            }else{
                                System.out.println("Error deleted.");
                            }
                        }else{
                            System.out.println("Student Not Found!");
                        }
                    }else{
                        String name = sc.next();
                        if(service.searchByName(name) != null){
                            if(service.searchByName(name).size() > 1){
                                for(Student s :service.searchByName(name)){
                                    System.out.println(s);
                                }
                                System.out.println("=================== Choose Student Id For Delete =============================");
                                System.out.print("Enter Student ID : ");
                                int id = sc.nextInt();
                                if(service.checkStudent(name,id) != null){
                                    if(service.deleteStudent(id)){
                                        System.out.println("Success deleted.");
                                    }else{
                                        System.out.println("Error deleted.");
                                    }
                                }else{
                                    System.out.println(name + " not found ID : " + id);
                                }

                            }else{

                                if(service.deleteStudentByName(name)){
                                    System.out.println("Success deleted.");
                                }else{
                                    System.out.println("Error deleted.");
                                }
                            }
                        }else{

                            System.out.println("Student Empty!");
                        }
                    }
                    break;

                case 6:
                    System.out.println("==================== Sort By =========================");
                    System.out.println("Enter Column Name : ");
                    String cName = sc.next();
                    System.out.println("Enter Sort as (ASC/DESC) :");
                    String sortAs = sc.next();
                    if(service.validationColumn(cName) != null && sortAs.trim().equalsIgnoreCase("desc") || sortAs.trim().equalsIgnoreCase("asc") ){
                        service.sortBy(service.validationColumn(cName),sortAs);
                        for (Student s: service.sortBy(service.validationColumn(cName),sortAs)){
                            System.out.println(s);
                        }
                    }else{
                        System.out.println("Invalided Input SortAS or column");
                    }

                    break;
                case 7:
                    System.out.println("Program close...");
                    break;

                default:
                    System.out.println("Invalided Option!!!");
                    break;
            }



        }while (option != 7);
    }

}
