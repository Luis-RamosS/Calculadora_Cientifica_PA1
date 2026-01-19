package Calculadora.OperacionesBasicas.Constructores;
import java.util.Scanner;

public class Division {
    double numero1;
    double numero2;


    public void resultado(){

        Scanner sc =new Scanner(System.in);
        System.out.println("Ingrese dos numeros: ");
        numero1 = sc.nextInt();

        do {

            numero2 = sc.nextInt();
            if(numero2==0)
            {
                System.out.println("No se puede dividir entre cero!");
            }
        }while (numero2==0);
        System.out.println(numero1/numero2);
    }
}
