package Calculadora.FuncionesTrigonometricas;

import Calculadora.FuncionesTrigonometricas.Constructores.*;

import java.util.Scanner;

public class FuncionesTrigonometricas {
    public void SubMenu(){
        boolean continuar=true;

        Scanner sc =new Scanner(System.in);

        do {
            System.out.println("Funciones Trigonometricas");
            System.out.println("1) Seno");
            System.out.println("2) Coseno");
            System.out.println("3) Tangente");
            System.out.println("4) Secante");
            System.out.println("5) Cosecante");
            System.out.println("6) Cotangente");

            System.out.println("4) Regresar al Menu");
            System.out.println("Ingrese una opcion: ");
            int opc= sc.nextInt();
            switch (opc){
                case 1:
                    System.out.println("Ingrese el angulo en grados: ");
                    double angSen=sc.nextDouble();
                    Sen s=new Sen(angSen);
                    s.resultado();
                    break;
                case 2:
                    System.out.println("Ingrese el angulo en grados: ");
                    double angCos=sc.nextDouble();
                    Cos c=new Cos(angCos);
                    c.resultado();
                    break;
                case 3:
                    System.out.println("Ingrese el angulo en grados: ");
                    double angTan=sc.nextDouble();
                    Tan t=new Tan(angTan);
                    t.resultado();
                    break;
                case 4:
                    System.out.println("Ingrese el angulo en grados: ");
                    double angSec=sc.nextDouble();
                    Sec S=new Sec(angSec);
                    S.resultado();
                    break;
                case 5:
                    System.out.println("Ingrese el angulo en grados: ");
                    double angCsc=sc.nextDouble();
                    Csc C=new Csc(angCsc);
                    C.resultado();
                    break;
                case 6:
                    System.out.println("Ingrese el angulo en grados: ");
                    double angCot=sc.nextDouble();
                    Cot Ct=new Cot(angCot);
                    Ct.resultado();
                    break;
                case 7:
                    continuar=false;
                    break;
                default:
                    System.out.println("Opcion No valida");
                    break;
            }
        }while(continuar);
    }
}