package codelogic.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Un módulo de aprendizaje con su única lección. Además del título y la
 * descripción corta que se muestran en la tarjeta del módulo, guarda el
 * contenido completo de la lección y el ejercicio de la consola.
 */
public class Tema {
    private int id;
    private String titulo;
    private String descripcion;
    private String nivel;
    private String duracion;
    private String introduccion;
    private List<String> objetivos = new ArrayList<>();
    private List<Seccion> secciones = new ArrayList<>();
    private List<String> erroresComunes = new ArrayList<>();
    private Ejercicio ejercicio;

    public Tema() {
    }

    public Tema(int id, String titulo, String descripcion) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public String getIntroduccion() {
        return introduccion;
    }

    public void setIntroduccion(String introduccion) {
        this.introduccion = introduccion;
    }

    public List<String> getObjetivos() {
        return objetivos;
    }

    public void setObjetivos(List<String> objetivos) {
        this.objetivos = objetivos;
    }

    public List<Seccion> getSecciones() {
        return secciones;
    }

    public void setSecciones(List<Seccion> secciones) {
        this.secciones = secciones;
    }

    public List<String> getErroresComunes() {
        return erroresComunes;
    }

    public void setErroresComunes(List<String> erroresComunes) {
        this.erroresComunes = erroresComunes;
    }

    public Ejercicio getEjercicio() {
        return ejercicio;
    }

    public void setEjercicio(Ejercicio ejercicio) {
        this.ejercicio = ejercicio;
    }

    /**
     * Parte de una lección: una explicación con un ejemplo de código opcional
     * (en Java o en C++) y la salida que produce ese ejemplo.
     */
    public static class Seccion {
        private String titulo;
        private String explicacion;
        private String lenguaje;
        private String codigo;
        private String salida;

        public Seccion() {
        }

        public Seccion(String titulo, String explicacion, String lenguaje, String codigo, String salida) {
            this.titulo = titulo;
            this.explicacion = explicacion;
            this.lenguaje = lenguaje;
            this.codigo = codigo;
            this.salida = salida;
        }

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public String getExplicacion() {
            return explicacion;
        }

        public void setExplicacion(String explicacion) {
            this.explicacion = explicacion;
        }

        public String getLenguaje() {
            return lenguaje;
        }

        public void setLenguaje(String lenguaje) {
            this.lenguaje = lenguaje;
        }

        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        public String getSalida() {
            return salida;
        }

        public void setSalida(String salida) {
            this.salida = salida;
        }
    }
}
