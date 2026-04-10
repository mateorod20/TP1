//Se debe ingresar la coordenada de un punto en el plano, es decir dos valores enteros x e y
//(distintos a cero). Posteriormente se debe imprimir en pantalla en que cuadrante se ubica
//dicho punto. (1º Cuadrante si x > 0 e y > 0 , 2º Cuadrante: x < 0 e y > 0, etc.)


import java.util.Scanner;

public class Punto5 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int x;
        int y;
        while(true){
            System.out.println("Ingrese la coordenada de un punto en el plano (x): ");
            x = sc.nextInt();
            if (x != 0){
                break;
            }else{
                System.out.println("Ingrese un numero distinto de 0");
            }

        }
        while(true){
            System.out.println("Ingrese la coordenada de un punto en el plano (y): ");
            y = sc.nextInt();
            if (y != 0){
                break;
            }else{
                System.out.println("Ingrese un numero distinto de 0");
            }

        }
        if(x > 0 && y > 0){
            System.out.println("la coordenada x = "+x+", y= "+y+ " se encuentra en el primer cuadrante");
        } else if (x < 0 && y > 0) {
            System.out.println("la coordenada x = "+x+", y= "+y+ " se encuentra en el segundo cuadrante");
        }
        else if (x < 0 && y < 0) {
            System.out.println("la coordenada x = "+x+", y= "+y+ " se encuentra en el tercer cuadrante");
        }
        else if (x > 0 && y < 0) {
            System.out.println("la coordenada x = "+x+", y= "+y+ " se encuentra en el cuarto cuadrante");
        }


    }

}
