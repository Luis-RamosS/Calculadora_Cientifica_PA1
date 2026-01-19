package Calculadora.OperacionesBasicas;

import Calculadora.OperacionesBasicas.Constructores.*;

import java.util.Scanner;

public class OperacionesBasicas {
    public void SubMenu(){
        boolean continuar=true;
        Suma sum=new Suma();
        Resta re =new Resta();
        Multiplicacion mul=new Multiplicacion();
        Division div= new Division();

        Scanner sc =new Scanner(System.in);

        do {
            System.out.println("Operaciones Basicas");
            System.out.println("1) Suma");
            System.out.println("2) Resta");
            System.out.println("3) Multiplicacion");
            System.out.println("4) Division");
            System.out.println("5) Regresar al Menu");
            System.out.println("Ingrese una opcion: ");
            int opc= sc.nextInt();
            switch (opc){
                case 1:
                    sum.resultado();
                    break;
                case 2:
                    re.resultado();
                    break;
                case 3:
                    mul.resultado();
                    break;
                case 4:
                    div.resultado();
                    break;
                case 5:
                    continuar=false;
                    break;
                default:
                    System.out.println("Opcion No valida");
                    break;
            }
        }while(continuar);
    }
}