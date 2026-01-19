package Calculadora.OperacionesBasicas.Constructores;
import java.util.Scanner;

public class Multiplicacion {
    int numero1;
    int numero2;


    public void resultado(){
        Scanner sc =new Scanner(System.in);

        System.out.println("Ingrese dos numeros: ");
        numero1= sc.nextInt();
        numero2= sc.nextInt();
        System.out.println(numero1*numero2);
    }
}
