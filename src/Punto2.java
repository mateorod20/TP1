//TRABAJO PRACTICO N°1

//Un alumno rinde tres parciales de una determinada materia. Hacer un sistema que diga si
//el alumno esta promocionado o no. Para promocionar el alumno debe tener un promedio
//de 8.


import java.util.Scanner;

public class Punto2 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        float nota1 = validarNota(sc,"primer");
        float nota2 = validarNota(sc,"segundo");
        float nota3 = validarNota(sc,"tercer");
        float promedio = (nota1 + nota2 + nota3) / 3 ;

        if (promedio >= 8){
            System.out.println("El alumno promociono la materia con nota: "+promedio);
        }
        else {
            System.out.println("El alumno no promociono la materia");
        }



    }

    public static float validarNota(Scanner sc, String orden){
        float nota;
        while (true){
            System.out.println("Ingrese la nota del " +orden+ " parcial:");
            nota = sc.nextFloat();
            if (nota < 11 && nota > 0){
                break;
            }else{
                System.out.println("Nota invalida ingrese una nota valida entre 1 y 10");
            }
        } return nota;

    }

}