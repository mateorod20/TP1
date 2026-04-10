
//Se ingresa por teclado un número positivo de uno o dos dígitos (1..99). Se debe mostrar un
//mensaje indicando si el número tiene uno o dos dígitos.

import java.util.Scanner;

public class Punto3{

            public static void main(String[] args){
                Scanner sc = new Scanner(System.in);

                int num;
                while(true){
                    System.out.println("Ingrese un numero: ");
                    num = sc.nextInt();
                    if (num >= 0 && num <= 100){
                        break;
                    }
                    else {
                        System.out.println("Ingrese un numero de dos cifras: ");
                    }
                }
                if(num < 10){
                    System.out.println("El numero ingresado tiene 1 cifra.");

                }
                else {

                    System.out.println("El numero ingresado tiene 2 cifras.");
                }

            }


        }