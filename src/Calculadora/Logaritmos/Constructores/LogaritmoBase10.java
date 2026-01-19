package Calculadora.Logaritmos.Constructores;

public class LogaritmoBase10 {
    double numero;

    // Constructor que recibe el dato
    public LogaritmoBase10(double numero) {
        this.numero = numero;
    }

    public void mostrarResultado() {
        if (numero <= 0) {
            System.out.println("Error: El número debe ser mayor a 0.");
        } else {
            System.out.println("Resultado: " + Math.log10(numero));
        }
    }
}