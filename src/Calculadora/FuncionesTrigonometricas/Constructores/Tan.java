package Calculadora.FuncionesTrigonometricas.Constructores;

public class Tan {
    double grados;
    public Tan(double g){
        this.grados=g;
    }
    public void resultado(){
        if (Math.abs(grados%180)==90){
            System.out.println("La tangente de "+grados+"° es indefinida");
            } else{
            double radianes=Math.toRadians(grados);
            double resultado=Math.tan(radianes);
            System.out.println("Resultado:"+resultado);
        }


    }
}
