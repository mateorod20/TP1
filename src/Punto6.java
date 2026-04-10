

//Realizar un sistema que lea los lados de n triángulos, e informar:
//a) De cada uno de ellos, qué tipo de triángulo es: equilátero (tres lados iguales), isósceles
//(dos lados iguales), o escaleno (ningún lado igual)
//b) Cantidad de triángulos de cada tipo.
//c) Tipo de triángulo que posee menor cantidad.


import java.util.Random;
import java.util.Scanner;

public class Punto6 {

        public static void main(String[] args){

            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese la cantidad de triangulos: ");
            int n = sc.nextInt();
            Random rd = new Random();
            int escaleno = 0;
            int isosceles =0;
            int equilatero = 0;

                for (int i = 0; i < n; i++ ){

                        int ladoA = rd.nextInt(10)+1;
                        int ladoB = rd.nextInt(10)+1;
                        int ladoC = rd.nextInt(10)+1;



                        if (ladoA == ladoB && ladoB == ladoC){

                            System.out.println("Lado A: "+ladoA+" Lado B :"+ladoB+" Lado C: "+ladoC+" EL triangulo es equilatero porque sus lados son iguales.");
                            equilatero = equilatero + 1;
                        } else if (ladoA == ladoB  && ladoB != ladoC ) {

                            System.out.println("Lado A :"+ladoA+" Lado B: "+ladoB+" Lado C: "+ladoC+" EL triangulo es isosceles porque dos de sus lados son iguales.");
                            isosceles = isosceles + 1;
                        }else if(ladoA != ladoB  && ladoB != ladoC && ladoA != ladoC) {
                            System.out.println("Lado A: " + ladoA + " Lado B: " + ladoB + " Lado C: " + ladoC + " EL triangulo es escaleno porque no tiene ningun lado igual al otro.");
                            escaleno = escaleno + 1;
                        }


                }
            System.out.println("---------------------------------------------------------\n");
            System.out.println("Hay "+isosceles+" Triangulos isosceles");
            System.out.println("Hay "+escaleno+" Triangulos escalenos");
            System.out.println("Hay "+equilatero+" Triangulos equilateros\n");
            System.out.println("---------------------------------------------------------");



                if (escaleno > equilatero && isosceles > equilatero){
                    System.out.println("El que posee menor cantidad es el equilatero: ");
                }
                else if (equilatero > isosceles && escaleno > isosceles){
                    System.out.println("El que posee menor cantidad es el isosceles");
                } else if (equilatero > escaleno &&  isosceles > escaleno) {
                    System.out.println("El que posee menor cantidad es el escaleno");
                }


        }
}
