package codelogic.service;

import codelogic.model.Tema;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class TemaService {

    private final List<Tema> temas = new ArrayList<>();
    private final Map<String, String> glosario = new LinkedHashMap<>();

    public TemaService() {
        cargarTemas();
        cargarGlosario();
    }

    // IMPORTANTE: reemplaza estos 6 módulos por los del Hito 1
    private void cargarTemas() {
        temas.add(new Tema(1, "Variables y tipos de datos",
                "Cómo guardar información en la memoria: int, double, String y boolean."));
        temas.add(new Tema(2, "Operadores",
                "Operaciones aritméticas, de comparación y lógicas."));
        temas.add(new Tema(3, "Condicionales",
                "Tomar decisiones en el programa con if, else y switch."));
        temas.add(new Tema(4, "Ciclos",
                "Repetir instrucciones con for, while y do-while."));
        temas.add(new Tema(5, "Métodos",
                "Dividir el programa en partes reutilizables con parámetros y retorno."));
        temas.add(new Tema(6, "Arreglos",
                "Guardar varios datos del mismo tipo en una sola estructura."));
    }

    // Roberto puede reemplazar las definiciones por las suyas
    private void cargarGlosario() {
        glosario.put("Algoritmo", "Conjunto ordenado de pasos para resolver un problema.");
        glosario.put("Programa", "Conjunto de instrucciones que la computadora puede ejecutar.");
        glosario.put("Variable", "Espacio de memoria con nombre donde se guarda un dato que puede cambiar.");
        glosario.put("Constante", "Valor que no cambia durante la ejecución del programa.");
        glosario.put("Tipo de dato", "Clase de valor que guarda una variable, como int, double o String.");
        glosario.put("Operador", "Símbolo que realiza una operación, como +, - o ==.");
        glosario.put("Expresión", "Combinación de valores, variables y operadores que produce un resultado.");
        glosario.put("Condicional", "Estructura que ejecuta código solo si se cumple una condición.");
        glosario.put("Ciclo", "Estructura que repite un bloque de código varias veces.");
        glosario.put("Método", "Bloque de código con nombre que realiza una tarea y se puede reutilizar.");
        glosario.put("Parámetro", "Dato que recibe un método para poder trabajar.");
        glosario.put("Arreglo", "Estructura que guarda varios datos del mismo tipo en posiciones numeradas.");
        glosario.put("Clase", "Molde que define los atributos y comportamientos de un objeto.");
        glosario.put("Objeto", "Instancia creada a partir de una clase.");
        glosario.put("Compilador", "Programa que traduce el código fuente a un formato que la máquina ejecuta.");
    }

    public List<Tema> obtenerTemas() {
        return temas;
    }

    public Tema obtenerTemaPorId(int id) {
        for (Tema t : temas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public Map<String, String> obtenerGlosario() {
        return glosario;
    }
}
