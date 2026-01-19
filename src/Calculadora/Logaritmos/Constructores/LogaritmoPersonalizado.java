package Calculadora.Logaritmos.Constructores;

public class LogaritmoPersonalizado {

    double numero;
    double base;

    public LogaritmoPersonalizado(double n, double b){

    this.numero=n;
    this.base=b;
    }

    public void resultado(){
        if(base<=0||base==1){
            System.out.println("La base debe ser mayor a 0 y diferente de 1");
        } else if (numero<=0) {
            System.out.println("El numero debe ser mayor a 0");
        } else{
            double resultado=Math.log(numero)/Math.log(base);
            System.out.println("Resultado: "+resultado);
        }
    }

}
