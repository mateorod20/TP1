        //TRABAJO PRACTICO N°1

//Ingresar la nota de una determinada materia. El sistema debe decir que si el alumno tiene
//una nota menor a cuatro desaprobó la materia, si el alumno tiene una nota mayor a 4
//aprobó y si aprueba con 10 el alumno es sobresaliente.


        import java.util.Scanner;

        public class Punto1 {

                public static void main(String[] args){
                        Scanner sc = new Scanner(System.in);
                        float matematica;

                        while(true){
                                System.out.println("Ingrese la nota de matematicas: ");
                                matematica = sc.nextFloat();
                                if (matematica < 11 && matematica > 0){
                                        break;
                                }else{
                                        System.out.println("Nota invalida ingrese una nota valida entre 1 y 10");
                                }


                        }

                                if (matematica < 4) {
                                        System.out.println("El alumno desaprobo matematicas, su nota es: " + matematica);
                                } else if (matematica > 4 && matematica < 10) {
                                        System.out.println("El alumno aprobo matematicas, su nota es: " + matematica);
                                } else if (matematica == 10) {
                                        System.out.println("El alumno es sobresaliente, su nota es: " + matematica);
                                }



                }




        }