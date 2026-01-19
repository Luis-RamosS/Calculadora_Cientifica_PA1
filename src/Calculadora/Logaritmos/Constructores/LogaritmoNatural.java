package Calculadora.Logaritmos.Constructores;

public class LogaritmoNatural {
    double valor;
    public LogaritmoNatural(double v){
        this.valor=v;
    }
    public void resultado(){
        if(valor<=0){
            System.out.println("El numero debe ser mayor a 0 para calcular ln");

        }else{
            System.out.println("Resultado: "+Math.log(valor));
        }
    }
}
