package codelogic.service;

import codelogic.model.Ejercicio;
import codelogic.model.Resultado;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class PracticaService {

    private static final double NOTA_MINIMA = 0;
    private static final double NOTA_MAXIMA = 20;
    private static final double NOTA_APROBACION = 14; // equivale a 7/10
    private static final int SERIE_MAXIMA = 50;

    /** Intentos permitidos por reto en la página de prácticas. */
    public static final int MAX_INTENTOS = 3;

    private final List<Ejercicio> retos = new ArrayList<>();

    public PracticaService() {
        cargarRetos();
    }

    // ---------------------------------------------------------------
    // RETOS DE CONSOLA (Java y C++)
    // ---------------------------------------------------------------
    private void cargarRetos() {
        Ejercicio r1 = reto(1, "Variables", "Java", "Declarar un entero en Java",
                "Declara una variable entera llamada edad con el valor 18 y muéstrala en consola.",
                """
                public class Reto {
                    public static void main(String[] args) {
                        // Escribe tu código aquí

                    }
                }""");
        r1.regla("\\bint\\s+edad\\b", "En Java los números enteros se declaran con int: int edad ...")
                .regla("int\\s+edad\\s*=\\s*18\\s*;", "Asigna el valor con = y termina con punto y coma: int edad = 18;")
                .regla("System\\.out\\.println\\s*\\(\\s*edad\\s*\\)\\s*;",
                        "Muestra la variable sin comillas: System.out.println(edad);");
        r1.setSalidaEsperada("18");
        r1.setSolucion("""
                int edad = 18;
                System.out.println(edad);""");
        r1.setExplicacion("int guarda números enteros. Se declara con tipo, nombre y valor, y se muestra con System.out.println.");

        Ejercicio r2 = reto(2, "Variables", "C++", "Declarar un texto en C++",
                "Declara una variable de texto llamada nombre con el valor \"Ana\" y muéstrala con cout.",
                """
                #include <iostream>
                #include <string>
                using namespace std;

                int main() {
                    // Escribe tu código aquí

                    return 0;
                }""");
        r2.regla("^(?!.*\\bString\\s+nombre).*$", "En C++ el tipo de texto se escribe en minúscula: string, no String.")
                .regla("\\bstring\\s+nombre\\b", "Declara la variable con el tipo string: string nombre ...")
                .regla("string\\s+nombre\\s*=\\s*\"Ana\"\\s*;", "El valor va entre comillas dobles: string nombre = \"Ana\";")
                .regla("cout\\s*<<\\s*nombre\\b", "Muestra la variable con cout << nombre;")
                .regla("cout\\s*<<\\s*nombre\\b[^;]*;", "Termina la instrucción cout con punto y coma.");
        r2.setSalidaEsperada("Ana");
        r2.setSolucion("""
                string nombre = "Ana";
                cout << nombre << endl;""");
        r2.setExplicacion("En C++ el texto usa el tipo string (en minúscula, de la biblioteca <string>) y se muestra con cout <<.");

        Ejercicio r3 = reto(3, "Salida de datos", "Java", "Mostrar un mensaje en Java",
                "Muestra en consola exactamente el texto: Bienvenido a CodeLogic",
                """
                public class Reto {
                    public static void main(String[] args) {
                        // Escribe tu código aquí

                    }
                }""");
        r3.regla("System\\.out\\.print(ln)?\\s*\\(", "Para mostrar texto en Java usa System.out.println(...).")
                .regla("System\\.out\\.print(ln)?\\s*\\(\\s*\"", "El texto debe ir entre comillas dobles.")
                .regla("System\\.out\\.print(ln)?\\s*\\(\\s*\"Bienvenido a CodeLogic\"\\s*\\)",
                        "Revisa el texto: debe ser exactamente \"Bienvenido a CodeLogic\", con las mismas mayúsculas.")
                .regla("System\\.out\\.print(ln)?\\s*\\(\\s*\"Bienvenido a CodeLogic\"\\s*\\)\\s*;",
                        "Falta el punto y coma al final.");
        r3.setSalidaEsperada("Bienvenido a CodeLogic");
        r3.setSolucion("System.out.println(\"Bienvenido a CodeLogic\");");
        r3.setExplicacion("System.out.println muestra el texto y salta de línea. Java distingue mayúsculas: System lleva S mayúscula.");

        Ejercicio r4 = reto(4, "Salida de datos", "C++", "Mostrar un mensaje en C++",
                "Muestra en consola el texto Bienvenido a CodeLogic usando cout y termina con un salto de línea.",
                """
                #include <iostream>
                using namespace std;

                int main() {
                    // Escribe tu código aquí

                    return 0;
                }""");
        r4.regla("^(?!.*System\\.out).*$", "System.out.println es de Java. En C++ se usa cout << ...")
                .regla("\\bcout\\b", "Para mostrar texto en C++ usa cout.")
                .regla("cout\\s*<<", "Después de cout va el operador << para enviar el texto.")
                .regla("cout\\s*<<\\s*\"Bienvenido a CodeLogic\"", "El texto va entre comillas dobles y debe ser exactamente \"Bienvenido a CodeLogic\".")
                .regla("\"Bienvenido a CodeLogic\"\\s*<<\\s*endl\\s*;", "Agrega << endl; para el salto de línea y termina con punto y coma.");
        r4.setSalidaEsperada("Bienvenido a CodeLogic");
        r4.setSolucion("cout << \"Bienvenido a CodeLogic\" << endl;");
        r4.setExplicacion("cout envía datos a la consola con el operador <<. endl agrega el salto de línea.");

        Ejercicio r5 = reto(5, "Condicionales", "Java", "Aprobado o reprobado",
                "La variable nota ya vale 15. Si nota es mayor o igual a 14 muestra \"Aprobado\"; si no, muestra \"Reprobado\".",
                """
                public class Reto {
                    public static void main(String[] args) {
                        int nota = 15;
                        // Escribe tu código aquí

                    }
                }""");
        r5.regla("\\bif\\s*\\(", "Usa una estructura if (condición) { ... }.")
                .regla("if\\s*\\(\\s*nota\\s*>=\\s*14\\s*\\)", "La condición debe ser nota >= 14.")
                .regla("System\\.out\\.println\\s*\\(\\s*\"Aprobado\"\\s*\\)\\s*;", "Dentro del if muestra \"Aprobado\" con System.out.println.")
                .regla("\\belse\\b", "Falta el bloque else para el caso contrario.")
                .regla("else\\s*\\{?\\s*System\\.out\\.println\\s*\\(\\s*\"Reprobado\"\\s*\\)\\s*;",
                        "Dentro del else muestra \"Reprobado\".");
        r5.setSalidaEsperada("Aprobado");
        r5.setSolucion("""
                if (nota >= 14) {
                    System.out.println("Aprobado");
                } else {
                    System.out.println("Reprobado");
                }""");
        r5.setExplicacion("Como nota vale 15, la condición nota >= 14 es verdadera y se muestra Aprobado.");

        Ejercicio r6 = reto(6, "Condicionales", "C++", "Par o impar",
                "La variable numero ya vale 7. Muestra \"Par\" si es divisible para 2 y \"Impar\" en caso contrario.",
                """
                #include <iostream>
                using namespace std;

                int main() {
                    int numero = 7;
                    // Escribe tu código aquí

                    return 0;
                }""");
        r6.regla("\\bif\\s*\\(", "Usa una estructura if (condición) { ... }.")
                .regla("%\\s*2", "Para saber si un número es par usa el residuo de dividir para 2: numero % 2.")
                .regla("if\\s*\\(\\s*numero\\s*%\\s*2\\s*==\\s*0\\s*\\)", "La condición completa es numero % 2 == 0 (dos signos igual para comparar).")
                .regla("cout\\s*<<\\s*\"Par\"", "Dentro del if muestra \"Par\" con cout.")
                .regla("else\\s*\\{?\\s*cout\\s*<<\\s*\"Impar\"", "Agrega un else que muestre \"Impar\" con cout.");
        r6.setSalidaEsperada("Impar");
        r6.setSolucion("""
                if (numero % 2 == 0) {
                    cout << "Par" << endl;
                } else {
                    cout << "Impar" << endl;
                }""");
        r6.setExplicacion("7 % 2 es 1, la condición es falsa y se ejecuta el else.");

        Ejercicio r7 = reto(7, "Ciclos", "Java", "Contar del 1 al 5",
                "Con un ciclo for muestra los números del 1 al 5, uno por línea.",
                """
                public class Reto {
                    public static void main(String[] args) {
                        // Escribe tu código aquí

                    }
                }""");
        r7.regla("\\bfor\\s*\\(", "Usa un ciclo for (inicio; condición; incremento).")
                .regla("for\\s*\\(\\s*int\\s+i\\s*=\\s*1\\s*;", "Empieza el contador en 1: for (int i = 1; ...).")
                .regla("for\\s*\\([^;]*;\\s*i\\s*(<=\\s*5|<\\s*6)\\s*;", "La condición debe llegar hasta 5: i <= 5.")
                .regla("for\\s*\\([^;]*;[^;]*;\\s*(i\\+\\+|\\+\\+i|i\\s*\\+=\\s*1)\\s*\\)", "Incrementa el contador con i++.")
                .regla("System\\.out\\.println\\s*\\(\\s*i\\s*\\)\\s*;", "Dentro del ciclo muestra el contador: System.out.println(i);");
        r7.setSalidaEsperada("1\n2\n3\n4\n5");
        r7.setSolucion("""
                for (int i = 1; i <= 5; i++) {
                    System.out.println(i);
                }""");
        r7.setExplicacion("El for inicia i en 1, se repite mientras i <= 5 y aumenta i en 1 en cada vuelta.");

        Ejercicio r8 = reto(8, "Ciclos", "C++", "Cuenta regresiva con while",
                "La variable i ya vale 3. Con un ciclo while muestra 3, 2 y 1, uno por línea.",
                """
                #include <iostream>
                using namespace std;

                int main() {
                    int i = 3;
                    // Escribe tu código aquí

                    return 0;
                }""");
        r8.regla("\\bwhile\\s*\\(", "Usa un ciclo while (condición) { ... }.")
                .regla("while\\s*\\(\\s*i\\s*(>=\\s*1|>\\s*0)\\s*\\)", "La condición debe seguir mientras i sea mayor que 0: while (i > 0).")
                .regla("cout\\s*<<\\s*i\\b", "Dentro del ciclo muestra i con cout << i << endl;")
                .regla("(i--|--i|i\\s*-=\\s*1|i\\s*=\\s*i\\s*-\\s*1)", "Resta 1 a i en cada vuelta (i--); si no, el ciclo nunca termina.");
        r8.setSalidaEsperada("3\n2\n1");
        r8.setSolucion("""
                while (i > 0) {
                    cout << i << endl;
                    i--;
                }""");
        r8.setExplicacion("while revisa la condición antes de cada vuelta. Al restar 1 a i, en algún momento i > 0 deja de cumplirse.");
    }

    private Ejercicio reto(int id, String tipo, String lenguaje, String titulo, String enunciado, String codigoInicial) {
        Ejercicio e = new Ejercicio(id, enunciado, tipo);
        e.setLenguaje(lenguaje);
        e.setTitulo(titulo);
        e.setCodigoInicial(codigoInicial);
        retos.add(e);
        return e;
    }

    public List<Ejercicio> obtenerRetos() {
        return retos;
    }

    public Ejercicio obtenerReto(int id) {
        for (Ejercicio e : retos) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    /**
     * Revisa el código del estudiante contra las reglas del ejercicio.
     * No compila ni ejecuta: quita comentarios, une el código en una sola
     * línea y comprueba cada patrón en orden. Devuelve la pista de la primera
     * regla que no se cumple o, si todas se cumplen, la salida del programa.
     */
    public Resultado comprobar(Ejercicio ejercicio, String codigo) {
        String original = (codigo == null) ? "" : codigo;
        String limpio = normalizar(original);
        if (limpio.isEmpty()) {
            return new Resultado(original, "Escribe tu código antes de comprobar.", false,
                    "No hay código para revisar.");
        }
        List<String> patrones = ejercicio.getPatrones();
        for (int i = 0; i < patrones.size(); i++) {
            if (!Pattern.compile(patrones.get(i)).matcher(limpio).find()) {
                String pista = ejercicio.getPistas().get(i);
                return new Resultado(original, pista, false, "Revisión: " + pista);
            }
        }
        return new Resultado(original, "Correcto. " + ejercicio.getExplicacion(), true,
                ejercicio.getSalidaEsperada());
    }

    /** Quita comentarios (respetando el texto entre comillas) y une los espacios. */
    static String normalizar(String codigo) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int n = codigo.length();
        while (i < n) {
            char c = codigo.charAt(i);
            if (c == '"' || c == '\'') {
                char cierre = c;
                sb.append(c);
                i++;
                while (i < n && codigo.charAt(i) != cierre && codigo.charAt(i) != '\n') {
                    if (codigo.charAt(i) == '\\' && i + 1 < n) {
                        sb.append(codigo.charAt(i)).append(codigo.charAt(i + 1));
                        i += 2;
                    } else {
                        sb.append(codigo.charAt(i));
                        i++;
                    }
                }
                if (i < n) {
                    sb.append(codigo.charAt(i));
                    i++;
                }
            } else if (c == '/' && i + 1 < n && codigo.charAt(i + 1) == '/') {
                while (i < n && codigo.charAt(i) != '\n') {
                    i++;
                }
            } else if (c == '/' && i + 1 < n && codigo.charAt(i + 1) == '*') {
                int fin = codigo.indexOf("*/", i + 2);
                i = (fin < 0) ? n : fin + 2;
            } else {
                sb.append(c);
                i++;
            }
        }
        return sb.toString().replaceAll("\\s+", " ").trim();
    }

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
