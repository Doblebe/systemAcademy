package service;

import domain.Student;

import java.util.List;
import java.util.Scanner;

public class StudentService {

    Scanner sc = new Scanner(System.in);

    // Instancia unica de Student
    private final Student student;

    public StudentService(Student student) {
        this.student = student; // Esto es una inyeccion de dependencias
    }

    public Student createStudentService() {

        System.out.println("Seleccione el dato a ingresar \n" +
                "1. id \n" +
                "2. Nombre");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option) {
            case 1:
                System.out.println("Actualizar id");
                int id = sc.nextInt();
                sc.nextLine();
                student.setId(id);
                break;
            case 2:
                System.out.println("Actualizar Nombre");
                String name = sc.nextLine();
                student.setName(name);
                break; // Faltaba punto y coma
            default:
                System.out.println("Seleccione una opción valida");
        }

        return student;
    }

    public Student updateStudentService() {

        System.out.println("Seleccione el dato a actualizar \n" +
                "1. id \n" +
                "2. Nombre \n" +
                "3. Apellido \n" +
                "4. Email \n" +
                "5. Estado ");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option) {
            case 1:
                System.out.println("Actualizar id");
                int id = sc.nextInt();
                sc.nextLine();
                student.setId(id);
                break;
            case 2:
                System.out.println("Actualizar Nombre");
                String name = sc.nextLine();
                student.setName(name);
                break;
            default:
                System.out.println("Seleccione una opción valida");
        }

        return student;
    }

    public Student getStudentById(int id) {
        // Implementar lógica de búsqueda
        return student;
    }

    public List<Student> getAllStudents() {

        return null;
    }

    public void deleteStudentService(int id) {
//        // Implementar lógica de eliminación
//    }

}