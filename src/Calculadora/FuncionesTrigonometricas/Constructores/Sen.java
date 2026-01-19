package Calculadora.FuncionesTrigonometricas.Constructores;

public class Sen {
    double grados;
    public Sen(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double resultado=Math.sin(radianes);
        System.out.println("Resultado:"+resultado);
    }
}
