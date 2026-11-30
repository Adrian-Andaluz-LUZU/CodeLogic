package codelogic.service;

import codelogic.model.Resultado;
import org.springframework.stereotype.Service;

@Service
public class PracticaService {

    // Cambia estos valores si el Hito 1 define otros
    private static final double NOTA_MINIMA = 0;
    private static final double NOTA_MAXIMA = 20;
    private static final double NOTA_APROBACION = 14; // equivale a 7/10
    private static final int SERIE_MAXIMA = 50;

    // Práctica 1: Selección (mayoría de edad con if/else)
    public Resultado validarEdad(Integer edad) {
        if (edad == null) {
            return new Resultado("", "Error: debes ingresar la edad", false);
        }
        if (edad < 0 || edad > 120) {
            return new Resultado(String.valueOf(edad), "Error: la edad debe estar entre 0 y 120", false);
        }
        if (edad >= 18) {
            return new Resultado(String.valueOf(edad), "Eres mayor de edad", true);
        } else {
            return new Resultado(String.valueOf(edad), "Eres menor de edad", true);
        }
    }

    // Práctica 2: Ciclos (serie de 1 hasta n con for)
    public Resultado generarSerie(Integer n) {
        if (n == null) {
            return new Resultado("", "Error: debes ingresar un número", false);
        }
        if (n < 1 || n > SERIE_MAXIMA) {
            return new Resultado(String.valueOf(n),
                    "Error: el número debe estar entre 1 y " + SERIE_MAXIMA, false);
        }
        StringBuilder serie = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            serie.append(i);
            if (i < n) {
                serie.append(", ");
            }
        }
        return new Resultado(String.valueOf(n), "Serie: " + serie, true);
    }

    // Práctica 3: Validación de nota (0 a 20) y aprobado/reprobado
    public Resultado validarNota(Double nota) {
        if (nota == null || nota.isNaN()) {
            return new Resultado("", "Error: debes ingresar una nota", false);
        }
        if (nota < NOTA_MINIMA || nota > NOTA_MAXIMA) {
            return new Resultado(String.valueOf(nota),
                    "Error: la nota debe estar entre 0 y 20", false);
        }
        if (nota >= NOTA_APROBACION) {
            return new Resultado(String.valueOf(nota), "Aprobado", true);
        } else {
            return new Resultado(String.valueOf(nota), "Reprobado", true);
        }
    }
}
