package modelo;

public class Imc {
    private double peso;
    private double altura;

    public Imc(double peso, double altura) {
        this.peso = peso;
        this.altura = altura;
    }

    public double calcularImc() {
        double alturaMetros = altura / 100; // convertir cm a m
        return peso / (alturaMetros * alturaMetros);
    }

    public String clasificarImc(double imc) {
        if (imc < 16.00) return "Infrapeso: Delgadez Severa";
        else if (imc < 17.00) return "Infrapeso: Delgadez Moderada";
        else if (imc < 18.50) return "Infrapeso: Delgadez Aceptable";
        else if (imc < 25.00) return "Peso Normal";
        else if (imc < 30.00) return "Sobrepeso";
        else if (imc < 35.00) return "Obeso: Tipo I";
        else if (imc <= 40.00) return "Obeso: Tipo II";
        else return "Obeso: Tipo III";
    }
}