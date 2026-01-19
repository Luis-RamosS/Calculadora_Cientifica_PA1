package Calculadora.FuncionesTrigonometricas.Constructores;

public class Csc {
    double grados;
    public Csc(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double sen=Math.sin(radianes);

        if(Math.abs(sen)<1e-10){
            System.out.println("La cosecante es indefinida para este angulo");
            }else{
            System.out.println("Resultado:"+(1/sen));
        }

    }
}
