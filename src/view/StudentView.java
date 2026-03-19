package view;

import domain.Student;
import service.StudentService;

import java.util.List;
import java.util.Scanner;

public class StudentView {

    Scanner sc = new Scanner(System.in);

    private final Student student;
    private final StudentService studentService;

    public StudentView(Student student, StudentService studentService) {
        this.student = student;
        this.studentService = studentService; // Esto es inyeccion de dependencias
    }

    public Student createStudent(Student student) {

        System.out.println("Ingrese el id del Estudiante");
        int id = sc.nextInt();
        student.setId(id);
        sc.nextLine();

        System.out.println("Ingrese el Nombre del Estudiante");
        String name = sc.nextLine();
        student.setName(name);

        System.out.println("Ingrese el apellido del estudiante");
        String lastName = sc.nextLine();
        student.setLastName(lastName);

        return student;
    }

    public Student getStudentById(int id) {
        return studentService.getStudentById(id); // Faltaba return y punto y coma
    }

    public List<Student> getAllStudents() {
        return studentService.getAllStudents(); // Faltaba llamar al servicio
    }

    public void updateStudent() {
        studentService.updateStudentService(); // Corregido nombre del método
    }

    public void deleteStudent(int id) {
        studentService.deleteStudentService(id); // Faltaba llamar al servicio
    }

} // Faltaba cerrar la clase