
//Se carga una fecha (día, mes y año) por teclado. Mostrar un mensaje si corresponde al
//primer trimestre del año (enero, febrero o marzo), al segundo trimestre, al tercer trimestre
//o al cuarto trimestre. Cargar por teclado el valor numérico del día, mes y año.
//Ejemplo: dia:8 mes:4 año:2024


import java.util.Scanner;

public class Punto4 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int dia;
        int mes;
        int año;



        while(true){
            System.out.println("Ingrese el dia(1-31):");
             dia = sc.nextInt();
            if (dia < 32 && dia > 0){
                break;
            }else{
                System.out.println("Ingrese un dia valido (1-31)");
            }

        }
        while(true){
            System.out.println("Ingrese el mes(1-12):");
             mes = sc.nextInt();
            if (mes < 13 && mes >0){
                break;
            }else{
                System.out.println("Ingrese un mes valido (1-12)");
            }

        }
        while(true){
            System.out.println("Ingrese el año(1900-2100):");
             año = sc.nextInt();
            if (año <2101  && año > 1899){
                break;
            }else{
                System.out.println("Ingrese un mes valido (1-12)");
            }

        }



        if (mes > 0 && mes < 4){
            System.out.println("La fecha es:"+dia+"/"+mes+"/"+año+" y pertenece al primer trimestre del año");
        } else if (mes > 3 && mes < 7) {
            System.out.println("La fecha es:"+dia+"/"+mes+"/"+año+" y pertenece al segundo trimestre del año");
        }
        else if (mes > 6 && mes < 10) {
            System.out.println("La fecha es:"+dia+"/"+mes+"/"+año+" y pertenece al tercer trimestre del año");
        }
        else if (mes > 9 && mes < 13) {
            System.out.println("La fecha es:"+dia+"/"+mes+"/"+año+" y pertenece al cuarto trimestre del año");
        }


    }
}
