package codelogic.service;

import codelogic.model.Pregunta;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EvaluacionService {

    private final List<Pregunta> preguntas = new ArrayList<>();

    public EvaluacionService() {
        // Cada pregunta: id, texto, opciones, respuesta correcta (igual a una de las opciones)
        agregar(1, "¿Qué es un algoritmo?",
                List.of("Un lenguaje de programación", "Un conjunto ordenado de pasos para resolver un problema",
                        "Un tipo de variable", "Un error del programa"),
                "Un conjunto ordenado de pasos para resolver un problema");
        agregar(2, "¿Qué tipo de dato se usa para guardar un número entero?",
                List.of("String", "double", "int", "boolean"), "int");
        agregar(3, "¿Qué tipo de dato guarda solo verdadero o falso?",
                List.of("boolean", "int", "char", "String"), "boolean");
        agregar(4, "¿Qué estructura permite tomar decisiones?",
                List.of("for", "if", "while", "return"), "if");
        agregar(5, "¿Cuál es el resultado de 10 % 3?",
                List.of("0", "1", "3", "3.33"), "1");
        agregar(6, "¿Qué ciclo se usa cuando sabemos cuántas veces repetir?",
                List.of("for", "if", "switch", "break"), "for");
        agregar(7, "¿Cuál operador compara si dos valores son iguales?",
                List.of("=", "==", "!=", "=>"), "==");
        agregar(8, "¿Qué palabra se usa para devolver un valor desde un método?",
                List.of("void", "print", "return", "break"), "return");
        agregar(9, "¿En qué posición está el primer elemento de un arreglo en Java?",
                List.of("0", "1", "-1", "2"), "0");
        agregar(10, "¿Qué es una variable?",
                List.of("Un espacio de memoria con nombre que guarda un dato",
                        "Un tipo de ciclo", "Un error de compilación", "Un comentario"),
                "Un espacio de memoria con nombre que guarda un dato");
    }

    private void agregar(int id, String texto, List<String> opciones, String correcta) {
        preguntas.add(new Pregunta(id, texto, opciones, correcta));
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
