package codelogic.service;

import codelogic.model.Pregunta;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EvaluacionService {

    private final List<Pregunta> preguntas = new ArrayList<>();

    public EvaluacionService() {
        // Cada pregunta: id, texto, opciones, respuesta correcta (igual a una de las opciones) y explicación
        agregar(1, "¿Qué es un algoritmo?",
                List.of("Un lenguaje de programación", "Un conjunto ordenado de pasos para resolver un problema",
                        "Un tipo de variable", "Un error del programa"),
                "Un conjunto ordenado de pasos para resolver un problema",
                "Un algoritmo es la secuencia de pasos; el lenguaje es solo la forma de escribirlo.");
        agregar(2, "¿Qué tipo de dato se usa para guardar un número entero?",
                List.of("String", "double", "int", "boolean"), "int",
                "int guarda enteros. double guarda decimales y String guarda texto.");
        agregar(3, "¿Cómo se llama el tipo lógico (verdadero o falso) en C++?",
                List.of("boolean", "bool", "Boolean", "logic"), "bool",
                "En C++ es bool; en Java el mismo tipo se llama boolean.");
        agregar(4, "¿Qué estructura permite tomar decisiones?",
                List.of("for", "if", "while", "return"), "if",
                "if ejecuta un bloque solo cuando su condición es verdadera.");
        agregar(5, "¿Cuál es el resultado de 10 % 3?",
                List.of("0", "1", "3", "3.33"), "1",
                "% devuelve el residuo: 10 entre 3 da 3 y sobra 1.");
        agregar(6, "¿Qué ciclo se usa normalmente cuando sabemos cuántas veces repetir?",
                List.of("for", "if", "switch", "break"), "for",
                "for reúne en una línea el inicio, la condición y el incremento del contador.");
        agregar(7, "¿Cuál operador compara si dos valores son iguales?",
                List.of("=", "==", "!=", "=>"), "==",
                "== compara; = asigna un valor a una variable.");
        agregar(8, "¿Qué instrucción muestra un texto en consola en C++?",
                List.of("System.out.println", "print", "cout <<", "echo"), "cout <<",
                "En C++ se usa cout << \"texto\"; System.out.println es la forma de Java.");
        agregar(9, "¿En qué posición está el primer elemento de un arreglo en Java y C++?",
                List.of("0", "1", "-1", "2"), "0",
                "Los índices empiezan en 0, así que el último está en tamaño - 1.");
        agregar(10, "¿Qué es una variable?",
                List.of("Un espacio de memoria con nombre que guarda un dato",
                        "Un tipo de ciclo", "Un error de compilación", "Un comentario"),
                "Un espacio de memoria con nombre que guarda un dato",
                "Una variable tiene un nombre, un tipo y un valor que puede cambiar.");
    }

    private void agregar(int id, String texto, List<String> opciones, String correcta, String explicacion) {
        preguntas.add(new Pregunta(id, texto, opciones, correcta, explicacion));
    }

    public int totalPreguntas() {
        return preguntas.size();
    }

    /** Pregunta por posición (0 a 9), o null si no existe. */
    public Pregunta obtenerPregunta(int indice) {
        if (indice < 0 || indice >= preguntas.size()) {
            return null;
        }
        return preguntas.get(indice);
    }

    /** true si la respuesta es una de las opciones de la pregunta. */
    public boolean esOpcionValida(int indice, String respuesta) {
        Pregunta p = obtenerPregunta(indice);
        return p != null && respuesta != null && p.getOpciones().contains(respuesta);
    }

    /** Nota sobre 10 con un decimal. */
    public double notaSobreDiez(int puntaje) {
        return Math.round(puntaje * 100.0 / preguntas.size()) / 10.0;
    }

    public List<Pregunta> obtenerPreguntas() {
        return preguntas;
    }

    // respuestas: la opción elegida por cada pregunta, en el mismo orden. Devuelve cuántas acertó.
    public int calificar(List<String> respuestas) {
        int puntaje = 0;
        if (respuestas == null) {
            return 0;
        }
        for (int i = 0; i < preguntas.size() && i < respuestas.size(); i++) {
            String elegida = respuestas.get(i);
            if (elegida != null && elegida.equals(preguntas.get(i).getRespuestaCorrecta())) {
                puntaje++;
            }
        }
        return puntaje;
    }

    public String retroalimentacion(int puntaje) {
        int total = preguntas.size();
        if (puntaje == total) {
            return "¡Excelente! Dominas los conceptos básicos.";
        } else if (puntaje >= total * 0.7) {
            return "Muy bien, solo repasa los temas que fallaste.";
        } else if (puntaje >= total * 0.5) {
            return "Vas por buen camino, vuelve a revisar los módulos.";
        } else {
            return "Necesitas repasar los módulos antes de intentarlo otra vez.";
        }
    }
}
