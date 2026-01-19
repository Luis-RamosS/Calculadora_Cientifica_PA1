package Calculadora.FuncionesTrigonometricas.Constructores;

public class Cot {
    double grados;
    public Cot(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double tan=Math.tan(radianes);

        if(Math.abs(tan)<1e-10){
            System.out.println("La cosecante es indefinida para este angulo");
        }else{
            System.out.println("Resultado:"+(1/tan));
        }

    }
}
