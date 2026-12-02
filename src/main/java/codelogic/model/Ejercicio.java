package codelogic.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Un ejercicio que el estudiante resuelve escribiendo código.
 *
 * La comprobación no compila ni ejecuta el código: revisa, en orden, que el
 * texto escrito cumpla cada patrón (expresión regular). Si un patrón no se
 * cumple se muestra la pista que está en la misma posición. Si todos se
 * cumplen, se muestra la salida que produciría el programa.
 */
public class Ejercicio {
    private int id;
    private String enunciado;
    private String tipo;
    private String titulo;
    private String lenguaje;
    private String codigoInicial;
    private List<String> patrones = new ArrayList<>();
    private List<String> pistas = new ArrayList<>();
    private String salidaEsperada;
    private String solucion;
    private String explicacion;

    public Ejercicio() {
    }

    public Ejercicio(int id, String enunciado, String tipo) {
        this.id = id;
        this.enunciado = enunciado;
        this.tipo = tipo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    /** Tema del ejercicio, por ejemplo "Variables" o "Ciclos". */
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /** "Java" o "C++". */
    public String getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(String lenguaje) {
        this.lenguaje = lenguaje;
    }

    public String getCodigoInicial() {
        return codigoInicial;
    }

    public void setCodigoInicial(String codigoInicial) {
        this.codigoInicial = codigoInicial;
    }

    public List<String> getPatrones() {
        return patrones;
    }

    public void setPatrones(List<String> patrones) {
        this.patrones = patrones;
    }

    public List<String> getPistas() {
        return pistas;
    }

    public void setPistas(List<String> pistas) {
        this.pistas = pistas;
    }

    public String getSalidaEsperada() {
        return salidaEsperada;
    }

    public void setSalidaEsperada(String salidaEsperada) {
        this.salidaEsperada = salidaEsperada;
    }

    public String getSolucion() {
        return solucion;
    }

    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }

    public String getExplicacion() {
        return explicacion;
    }

    public void setExplicacion(String explicacion) {
        this.explicacion = explicacion;
    }

    /** Agrega una regla: el patrón que debe cumplirse y la pista si no se cumple. */
    public Ejercicio regla(String patron, String pista) {
        patrones.add(patron);
        pistas.add(pista);
        return this;
    }
}
