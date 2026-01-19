package Calculadora.Logaritmos;

import Calculadora.Logaritmos.Constructores.*;

import java.util.Scanner;

public class Logaritmos {
    public void SubMenu(){
        boolean continuar=true;



        Scanner sc =new Scanner(System.in);

        do {
            System.out.println("Logaritmos");
            System.out.println("1) Logaritmo natural");
            System.out.println("2) Logaritmo Base 10");
            System.out.println("3) Logaritmo personalizado");
            System.out.println("4) Regresar al Menu");
            System.out.println("Ingrese una opcion: ");
            int opc= sc.nextInt();
            switch (opc){
                case 1:
                    System.out.println("Ingrese un numero para logaritmo natural");
                    double v=sc.nextDouble();
                    LogaritmoNatural ln=new LogaritmoNatural(v);
                    ln.resultado();
                    break;
                case 2:
                    System.out.print("Ingrese el numero para logaritmo base 10: ");
                    double num = sc.nextDouble();
                    LogaritmoBase10 lb10 = new LogaritmoBase10(num);
                    lb10.mostrarResultado();
                    break;
                case 3:
                    System.out.println("Ingrese el numero: ");
                    double n=sc.nextDouble();
                    System.out.println("Ingrese la base: ");
                    double b=sc.nextDouble();
                    LogaritmoPersonalizado lp=new LogaritmoPersonalizado(n,b);
                    lp.resultado();
                    break;
                case 4:
                    continuar=false;
                    break;
                default:
                    System.out.println("Opcion No valida");
                    break;
            }
        }while(continuar);
    }
}