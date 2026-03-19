package UI;

import domain.Student;
import view.StudentView;

import java.util.Scanner;

public class MenuApp {

    Scanner sc = new Scanner(System.in);
    private final StudentView studentView;

    public MenuApp(StudentView )

public void mainMenu(){

    System.out.println("presione 1 para iniciar la aplicacion");

    int init = sc.nextInt();
    sc.nextLine();
    while(init !=0){

        System.out.println("Seleccione una opcion 1.registro 2. inicio de sesion 3.salir");

        int option = sc.nextInt();

        sc.nextLine();

        switch (option){

            case 1:
                System.out.println("crear usuario");
                studentView.createStudent();
                break
            case 2:
                System.out.println("iniciar sesion");
                break
            case 3:
                System.out.println("salir del sistema");
                init = 0;
            default:
                System.out.println("ingrese una opcion valida");
        }

    }
}

}
