package Calculadora.FuncionesTrigonometricas.Constructores;

public class Sec {
    double grados;
    public Sec(double g){
        this.grados=g;
    }
    public void resultado(){
        double radianes=Math.toRadians(grados);
        double cos=Math.cos(radianes);

        if(Math.abs(cos)<1e-10){
            System.out.println("La secante es indefinida para este angulo");
        }else{
            System.out.println("Resultado:"+(1/cos));
        }

    }
}
