package codelogic.service;

import codelogic.model.Ejercicio;
import codelogic.model.Tema;
import codelogic.model.Tema.Seccion;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Fuente única del contenido de los 6 módulos y del glosario.
 * Las páginas de inicio, módulos, lección y glosario se generan a partir de
 * estos datos, así que para cambiar o ampliar un módulo basta con editarlo aquí.
 */
@Service
public class TemaService {

    private static final String JAVA = "Java";
    private static final String CPP = "C++";
    private static final String TERMINAL = "Terminal";

    private final List<Tema> temas = new ArrayList<>();
    private final Map<String, String> glosario = new LinkedHashMap<>();
    private final List<Map<String, String>> conceptos = new ArrayList<>();

    public TemaService() {
        cargarTemas();
        cargarGlosario();
    }

    private void cargarTemas() {
        temas.add(introduccion());
        temas.add(variables());
        temas.add(operadores());
        temas.add(condicionales());
        temas.add(ciclos());
        temas.add(arreglos());
    }

    // ---------------------------------------------------------------
    // MÓDULO 1
    // ---------------------------------------------------------------
    private Tema introduccion() {
        Tema t = new Tema(1, "Introducción a Java",
                "Qué es Java, cómo se compara con C++ y cómo se escribe y ejecuta un primer programa.");
        t.setNivel("Básico");
        t.setDuracion("30 min");
        t.setIntroduccion("Java es un lenguaje de propósito general creado en 1995. Se usa en aplicaciones web, "
                + "apps de Android y sistemas empresariales. El código Java se compila a bytecode y la Máquina "
                + "Virtual de Java (JVM) lo ejecuta en cualquier sistema operativo. C++ es otro lenguaje muy usado, "
                + "más cercano a la máquina: se compila directamente a un ejecutable para cada sistema.");
        t.setObjetivos(List.of(
                "Conocer las características principales de Java.",
                "Reconocer la estructura básica de un programa.",
                "Comparar un programa de Java con su equivalente en C++.",
                "Mostrar mensajes en pantalla."));
        t.setSecciones(List.of(
                new Seccion("Características principales",
                        "Java es orientado a objetos, multiplataforma y fuertemente tipado: cada variable tiene un "
                                + "tipo fijo. La memoria se libera sola gracias al recolector de basura. En C++ el "
                                + "programador tiene más control sobre la memoria, pero también más responsabilidad.",
                        null, null, null),
                new Seccion("Estructura de un programa en Java",
                        "Todo programa vive dentro de una clase. El punto de entrada es el método main. "
                                + "Cada instrucción termina con punto y coma y los bloques se delimitan con llaves.",
                        JAVA,
                        """
                        public class HolaMundo {
                            public static void main(String[] args) {
                                System.out.println("Hola Mundo");
                            }
                        }""",
                        "Hola Mundo"),
                new Seccion("El mismo programa en C++",
                        "En C++ no hace falta una clase: el programa empieza en la función main. "
                                + "#include <iostream> trae la biblioteca de entrada y salida, cout muestra texto "
                                + "y endl agrega un salto de línea.",
                        CPP,
                        """
                        #include <iostream>
                        using namespace std;

                        int main() {
                            cout << "Hola Mundo" << endl;
                            return 0;
                        }""",
                        "Hola Mundo"),
                new Seccion("Compilar y ejecutar",
                        "En Java el archivo debe llamarse igual que la clase pública. Se compila con javac y se "
                                + "ejecuta con java. En C++ se compila con g++, que genera un ejecutable.",
                        TERMINAL,
                        """
                        # Java
                        javac HolaMundo.java
                        java HolaMundo

                        # C++
                        g++ hola.cpp -o hola
                        ./hola""",
                        "Hola Mundo")));
        t.setErroresComunes(List.of(
                "Olvidar el punto y coma al final de una instrucción.",
                "Nombrar el archivo distinto a la clase pública (HolaMundo.java).",
                "Escribir system.out.println en minúscula: Java distingue mayúsculas de minúsculas."));

        Ejercicio e = new Ejercicio(101, "Completa el programa para que muestre exactamente: Hola, CodeLogic", "Salida de datos");
        e.setTitulo("Tu primer mensaje");
        e.setLenguaje(JAVA);
        e.setCodigoInicial("""
                public class Saludo {
                    public static void main(String[] args) {
                        // Escribe aquí la instrucción que muestra el mensaje

                    }
                }""");
        e.regla("System\\.out\\.println\\s*\\(",
                        "Usa System.out.println(...) para mostrar texto en la consola.")
                .regla("System\\.out\\.println\\s*\\(\\s*\"Hola, CodeLogic\"\\s*\\)",
                        "El texto va entre comillas dobles y debe ser exactamente \"Hola, CodeLogic\".")
                .regla("System\\.out\\.println\\s*\\(\\s*\"Hola, CodeLogic\"\\s*\\)\\s*;",
                        "Falta el punto y coma al final de la instrucción.");
        e.setSalidaEsperada("Hola, CodeLogic");
        e.setSolucion("System.out.println(\"Hola, CodeLogic\");");
        e.setExplicacion("System.out.println muestra el texto entre comillas y salta a la siguiente línea.");
        t.setEjercicio(e);
        return t;
    }

    // ---------------------------------------------------------------
    // MÓDULO 2
    // ---------------------------------------------------------------
    private Tema variables() {
        Tema t = new Tema(2, "Variables y tipos de datos",
                "Cómo guardar información en memoria y qué tipos de datos ofrecen Java y C++.");
        t.setNivel("Básico");
        t.setDuracion("45 min");
        t.setIntroduccion("Una variable es un espacio de memoria con nombre donde guardamos un dato. Tanto en Java "
                + "como en C++ hay que declarar la variable indicando su tipo antes de usarla, porque el tipo "
                + "define qué valores puede guardar y qué operaciones admite.");
        t.setObjetivos(List.of(
                "Declarar e inicializar variables.",
                "Elegir el tipo de dato adecuado para cada valor.",
                "Reconocer las diferencias de tipos entre Java y C++.",
                "Usar constantes y conversiones de tipo."));
        t.setSecciones(List.of(
                new Seccion("Declarar e inicializar en Java",
                        "La sintaxis es: tipo nombre = valor; El nombre empieza con letra, no lleva espacios y "
                                + "por convención se escribe en camelCase.",
                        JAVA,
                        """
                        int edad = 18;
                        double precio = 15.50;
                        char inicial = 'C';
                        boolean activo = true;
                        String nombre = "Carlos";

                        System.out.println(nombre + " tiene " + edad + " años");""",
                        "Carlos tiene 18 años"),
                new Seccion("Las mismas variables en C++",
                        "Los tipos numéricos son iguales. Cambian dos cosas: el lógico se llama bool (no boolean) "
                                + "y el texto es string en minúscula, que necesita #include <string>.",
                        CPP,
                        """
                        int edad = 18;
                        double precio = 15.50;
                        char inicial = 'C';
                        bool activo = true;
                        string nombre = "Carlos";

                        cout << nombre << " tiene " << edad << " años" << endl;""",
                        "Carlos tiene 18 años"),
                new Seccion("Constantes",
                        "Un valor que no debe cambiar se declara con final en Java y con const en C++. "
                                + "Por convención el nombre va en MAYÚSCULAS.",
                        JAVA,
                        """
                        final double PI = 3.1416;      // Java
                        // const double PI = 3.1416;   // C++
                        double radio = 2;
                        System.out.println("Área: " + PI * radio * radio);""",
                        "Área: 12.5664"),
                new Seccion("Conversión de tipos",
                        "Pasar de int a double es automático. Al revés hay que hacerlo explícito y se pierden "
                                + "los decimales. Para convertir texto a número se usa Integer.parseInt.",
                        JAVA,
                        """
                        double nota = 8.9;
                        int notaEntera = (int) nota;            // 8
                        int numero = Integer.parseInt("25");    // 25
                        System.out.println(notaEntera + " " + (numero + 5));""",
                        "8 30")));
        t.setErroresComunes(List.of(
                "Usar una variable sin haberle asignado un valor.",
                "Confundir 'A' (char) con \"A\" (texto).",
                "Escribir String en C++ o string en Java: cada lenguaje usa su forma."));

        Ejercicio e = new Ejercicio(102, "Declara una variable double llamada precio con el valor 2.5 y muéstrala en consola.", "Variables");
        e.setTitulo("Guardar un precio");
        e.setLenguaje(JAVA);
        e.setCodigoInicial("""
                public class Tienda {
                    public static void main(String[] args) {
                        // 1. Declara la variable precio
                        // 2. Muestra su valor

                    }
                }""");
        e.regla("\\bdouble\\s+precio\\b",
                        "Declara la variable con el tipo double y el nombre precio.")
                .regla("double\\s+precio\\s*=\\s*2\\.5\\s*;",
                        "Asígnale el valor 2.5 (con punto decimal, no con coma) y termina con punto y coma.")
                .regla("System\\.out\\.println\\s*\\(\\s*precio\\s*\\)\\s*;",
                        "Muestra la variable con System.out.println(precio); sin comillas: con comillas "
                                + "se imprimiría la palabra precio.");
        e.setSalidaEsperada("2.5");
        e.setSolucion("""
                double precio = 2.5;
                System.out.println(precio);""");
        e.setExplicacion("double guarda números con decimales. Al imprimir la variable sin comillas se muestra su valor.");
        t.setEjercicio(e);
        return t;
    }

    // ---------------------------------------------------------------
    // MÓDULO 3
    // ---------------------------------------------------------------
    private Tema operadores() {
        Tema t = new Tema(3, "Operadores",
                "Operaciones aritméticas, de comparación, lógicas y de asignación en Java y C++.");
        t.setNivel("Básico");
        t.setDuracion("40 min");
        t.setIntroduccion("Los operadores son símbolos que realizan una operación sobre uno o más valores. "
                + "Con ellos hacemos cálculos, comparamos datos y combinamos condiciones. Java y C++ usan "
                + "prácticamente los mismos operadores.");
        t.setObjetivos(List.of(
                "Realizar cálculos con operadores aritméticos.",
                "Comparar valores con operadores relacionales.",
                "Combinar condiciones con operadores lógicos.",
                "Conocer el orden en que se evalúan las operaciones."));
        t.setSecciones(List.of(
                new Seccion("Aritméticos",
                        "Suma (+), resta (-), multiplicación (*), división (/) y módulo (%), que devuelve el "
                                + "residuo. Si divides dos enteros el resultado también es entero.",
                        JAVA,
                        """
                        int a = 17, b = 5;
                        System.out.println(a + b);    // 22
                        System.out.println(a / b);    // 3
                        System.out.println(a % b);    // 2
                        System.out.println(17.0 / 5); // 3.4""",
                        "22\n3\n2\n3.4"),
                new Seccion("Relacionales y lógicos",
                        "Los relacionales (==, !=, >, <, >=, <=) devuelven verdadero o falso. Los lógicos combinan "
                                + "condiciones: && (y), || (o) y ! (no). Para comparar textos en Java se usa equals().",
                        JAVA,
                        """
                        int nota = 8;
                        boolean asistio = true;
                        System.out.println(nota >= 7 && asistio);  // true
                        System.out.println("java".equals("java")); // true""",
                        "true\ntrue"),
                new Seccion("Asignación y precedencia",
                        "x += 5 equivale a x = x + 5. x++ suma 1 y x-- resta 1. Primero se resuelven los "
                                + "paréntesis, luego * / % y al final + -.",
                        JAVA,
                        """
                        int puntos = 10;
                        puntos += 5;
                        puntos++;
                        System.out.println(puntos + " " + (2 + 3 * 4) + " " + ((2 + 3) * 4));""",
                        "16 14 20"),
                new Seccion("Los mismos operadores en C++",
                        "Los operadores son iguales. Una diferencia: al mostrar un valor lógico con cout, C++ "
                                + "imprime 1 para verdadero y 0 para falso.",
                        CPP,
                        """
                        int a = 17, b = 5;
                        cout << a % b << endl;              // 2
                        cout << (a > b && b > 0) << endl;   // 1""",
                        "2\n1")));
        t.setErroresComunes(List.of(
                "Confundir = (asignar) con == (comparar).",
                "Comparar textos con == en Java en lugar de equals().",
                "Olvidar que 7 / 2 da 3 si ambos son enteros."));

        Ejercicio e = new Ejercicio(103, "Con las variables a y b ya declaradas, muestra el residuo de dividir a entre b.", "Operadores");
        e.setTitulo("Calcular un residuo");
        e.setLenguaje(JAVA);
        e.setCodigoInicial("""
                public class Residuo {
                    public static void main(String[] args) {
                        int a = 17;
                        int b = 5;
                        // Muestra el residuo de a entre b

                    }
                }""");
        e.regla("%", "El residuo se obtiene con el operador módulo: %.")
                .regla("a\\s*%\\s*b", "El orden importa: el residuo de a entre b es a % b.")
                .regla("System\\.out\\.println\\s*\\(\\s*a\\s*%\\s*b\\s*\\)\\s*;",
                        "Muestra el resultado directamente: System.out.println(a % b);");
        e.setSalidaEsperada("2");
        e.setSolucion("System.out.println(a % b);");
        e.setExplicacion("17 entre 5 da 3 y sobran 2. El operador % devuelve ese residuo.");
        t.setEjercicio(e);
        return t;
    }

    // ---------------------------------------------------------------
    // MÓDULO 4
    // ---------------------------------------------------------------
    private Tema condicionales() {
        Tema t = new Tema(4, "Estructuras condicionales",
                "Tomar decisiones con if, else if, else y switch en Java y C++.");
        t.setNivel("Básico");
        t.setDuracion("50 min");
        t.setIntroduccion("Las estructuras condicionales permiten que un programa ejecute un bloque de código "
                + "u otro según se cumpla o no una condición. La sintaxis de if y switch es la misma en Java y en C++.");
        t.setObjetivos(List.of(
                "Usar if y else para elegir entre dos caminos.",
                "Encadenar varias condiciones con else if.",
                "Usar switch para comparar una variable con varios valores.",
                "Escribir la misma decisión en Java y en C++."));
        t.setSecciones(List.of(
                new Seccion("if / else",
                        "Si la condición entre paréntesis es verdadera se ejecuta el primer bloque; si no, el bloque else.",
                        JAVA,
                        """
                        int edad = 16;
                        if (edad >= 18) {
                            System.out.println("Mayor de edad");
                        } else {
                            System.out.println("Menor de edad");
                        }""",
                        "Menor de edad"),
                new Seccion("else if",
                        "Evalúa varias condiciones en orden. Solo se ejecuta el primer bloque cuya condición sea verdadera.",
                        JAVA,
                        """
                        int nota = 8;
                        if (nota >= 9) {
                            System.out.println("Excelente");
                        } else if (nota >= 7) {
                            System.out.println("Aprobado");
                        } else {
                            System.out.println("Reprobado");
                        }""",
                        "Aprobado"),
                new Seccion("switch",
                        "Compara una variable con varios valores fijos. Cada case termina con break; default se "
                                + "ejecuta cuando ningún caso coincide.",
                        JAVA,
                        """
                        int dia = 3;
                        switch (dia) {
                            case 1: System.out.println("Lunes"); break;
                            case 2: System.out.println("Martes"); break;
                            case 3: System.out.println("Miércoles"); break;
                            default: System.out.println("Otro día");
                        }""",
                        "Miércoles"),
                new Seccion("La misma decisión en C++",
                        "La estructura es idéntica; solo cambia la instrucción que muestra el resultado.",
                        CPP,
                        """
                        int numero = 7;
                        if (numero % 2 == 0) {
                            cout << "Par" << endl;
                        } else {
                            cout << "Impar" << endl;
                        }""",
                        "Impar")));
        t.setErroresComunes(List.of(
                "Poner punto y coma después del if: if (x > 0); hace que el bloque se ejecute siempre.",
                "Olvidar el break en un switch y ejecutar varios casos.",
                "Ordenar mal los else if: la condición más general primero oculta a las demás."));

        Ejercicio e = new Ejercicio(104, "Escribe en C++ una decisión: si edad es mayor o igual a 18 muestra \"Mayor de edad\"; "
                + "si no, muestra \"Menor de edad\".", "Condicionales");
        e.setTitulo("¿Mayor o menor de edad?");
        e.setLenguaje(CPP);
        e.setCodigoInicial("""
                #include <iostream>
                using namespace std;

                int main() {
                    int edad = 20;
                    // Escribe aquí el if / else

                    return 0;
                }""");
        e.regla("\\bif\\s*\\(", "Empieza la decisión con if (condición).")
                .regla("if\\s*\\(\\s*edad\\s*>=\\s*18\\s*\\)",
                        "La condición debe ser edad >= 18, entre paréntesis después de if.")
                .regla("cout\\s*<<\\s*\"Mayor de edad\"",
                        "Dentro del if muestra el texto con cout << \"Mayor de edad\";")
                .regla("\\belse\\b", "Agrega un bloque else para el caso contrario.")
                .regla("else\\s*\\{?\\s*cout\\s*<<\\s*\"Menor de edad\"",
                        "Dentro del else muestra \"Menor de edad\" con cout.");
        e.setSalidaEsperada("Mayor de edad");
        e.setSolucion("""
                if (edad >= 18) {
                    cout << "Mayor de edad" << endl;
                } else {
                    cout << "Menor de edad" << endl;
                }""");
        e.setExplicacion("Como edad vale 20, la condición edad >= 18 es verdadera y se ejecuta el primer bloque.");
        t.setEjercicio(e);
        return t;
    }

    // ---------------------------------------------------------------
    // MÓDULO 5
    // ---------------------------------------------------------------
    private Tema ciclos() {
        Tema t = new Tema(5, "Estructuras repetitivas",
                "Repetir instrucciones con for, while y do-while en Java y C++.");
        t.setNivel("Intermedio");
        t.setDuracion("55 min");
        t.setIntroduccion("Un ciclo repite un bloque de código mientras se cumpla una condición. Evita escribir "
                + "la misma instrucción muchas veces y permite contar, acumular o recorrer datos. Java y C++ "
                + "comparten la misma sintaxis de ciclos.");
        t.setObjetivos(List.of(
                "Usar for cuando se conoce el número de repeticiones.",
                "Usar while y do-while cuando se repite según una condición.",
                "Construir contadores y acumuladores.",
                "Escribir el mismo ciclo en Java y en C++."));
        t.setSecciones(List.of(
                new Seccion("for",
                        "Tiene tres partes: inicialización, condición y actualización. Es ideal cuando sabemos "
                                + "cuántas veces repetir.",
                        JAVA,
                        """
                        for (int i = 1; i <= 5; i++) {
                            System.out.println("Vuelta " + i);
                        }""",
                        "Vuelta 1\nVuelta 2\nVuelta 3\nVuelta 4\nVuelta 5"),
                new Seccion("while",
                        "Revisa la condición antes de cada vuelta. Dentro del ciclo algo debe cambiar para que "
                                + "la condición llegue a ser falsa; si no, el ciclo es infinito.",
                        JAVA,
                        """
                        int cuenta = 3;
                        while (cuenta > 0) {
                            System.out.println(cuenta);
                            cuenta--;
                        }
                        System.out.println("Despegue");""",
                        "3\n2\n1\nDespegue"),
                new Seccion("do-while y acumuladores",
                        "do-while revisa la condición al final, así que se ejecuta al menos una vez. Un acumulador "
                                + "suma valores en cada vuelta.",
                        JAVA,
                        """
                        int i = 1, suma = 0;
                        do {
                            suma += i;
                            i++;
                        } while (i <= 4);
                        System.out.println("Suma: " + suma);""",
                        "Suma: 10"),
                new Seccion("Ciclos en C++",
                        "La sintaxis de for, while y do-while es la misma en C++.",
                        CPP,
                        """
                        for (int i = 2; i <= 10; i += 2) {
                            cout << i << " ";
                        }
                        cout << endl;""",
                        "2 4 6 8 10")));
        t.setErroresComunes(List.of(
                "Ciclos infinitos por no actualizar la variable de control.",
                "Usar < cuando se necesitaba <= y quedarse una vuelta corto.",
                "Declarar el acumulador dentro del ciclo, lo que lo reinicia en cada vuelta."));

        Ejercicio e = new Ejercicio(105, "Escribe en C++ un ciclo for que muestre los números del 1 al 3, uno por línea.", "Ciclos");
        e.setTitulo("Contar hasta 3");
        e.setLenguaje(CPP);
        e.setCodigoInicial("""
                #include <iostream>
                using namespace std;

                int main() {
                    // Escribe aquí el ciclo for

                    return 0;
                }""");
        e.regla("\\bfor\\s*\\(", "Usa un ciclo for (inicio; condición; incremento).")
                .regla("for\\s*\\(\\s*int\\s+i\\s*=\\s*1\\s*;",
                        "Empieza el contador en 1: for (int i = 1; ...).")
                .regla("for\\s*\\([^;]*;\\s*i\\s*(<=\\s*3|<\\s*4)\\s*;",
                        "La condición debe permitir llegar hasta 3: i <= 3.")
                .regla("for\\s*\\([^;]*;[^;]*;\\s*(i\\+\\+|\\+\\+i|i\\s*\\+=\\s*1)\\s*\\)",
                        "Incrementa el contador en cada vuelta con i++.")
                .regla("cout\\s*<<\\s*i\\b", "Dentro del ciclo muestra el contador: cout << i << endl;")
                .regla("cout\\s*<<\\s*i\\s*<<\\s*(endl|\"\\\\n\")",
                        "Agrega << endl para que cada número salga en su propia línea.");
        e.setSalidaEsperada("1\n2\n3");
        e.setSolucion("""
                for (int i = 1; i <= 3; i++) {
                    cout << i << endl;
                }""");
        e.setExplicacion("El ciclo empieza en 1, se repite mientras i <= 3 y suma 1 en cada vuelta.");
        t.setEjercicio(e);
        return t;
    }

    // ---------------------------------------------------------------
    // MÓDULO 6
    // ---------------------------------------------------------------
    private Tema arreglos() {
        Tema t = new Tema(6, "Arreglos y colecciones",
                "Guardar varios datos del mismo tipo en arreglos y listas en Java y C++.");
        t.setNivel("Intermedio");
        t.setDuracion("60 min");
        t.setIntroduccion("Un arreglo guarda varios valores del mismo tipo bajo un solo nombre. Cada valor ocupa "
                + "una posición numerada llamada índice, que empieza en 0. Cuando no sabemos cuántos elementos "
                + "habrá usamos una colección que crece: ArrayList en Java y vector en C++.");
        t.setObjetivos(List.of(
                "Declarar arreglos y acceder a sus elementos por índice.",
                "Recorrer arreglos con ciclos.",
                "Calcular sumas y promedios.",
                "Usar listas de tamaño variable en Java y C++."));
        t.setSecciones(List.of(
                new Seccion("Declarar y acceder",
                        "El tamaño se fija al crear el arreglo y se consulta con .length. El primer elemento está "
                                + "en el índice 0 y el último en length - 1.",
                        JAVA,
                        """
                        int[] notas = {8, 6, 10, 9};
                        System.out.println(notas[0]);       // 8
                        System.out.println(notas.length);   // 4""",
                        "8\n4"),
                new Seccion("Recorrer y promediar",
                        "Con un for clásico tenemos el índice; con for-each obtenemos directamente cada valor.",
                        JAVA,
                        """
                        int[] notas = {8, 6, 10, 9};
                        int suma = 0;
                        for (int n : notas) {
                            suma += n;
                        }
                        System.out.println("Promedio: " + (double) suma / notas.length);""",
                        "Promedio: 8.25"),
                new Seccion("Arreglos en C++",
                        "Los corchetes van después del nombre. Un arreglo de C++ no conoce su tamaño, así que "
                                + "se guarda en una constante aparte.",
                        CPP,
                        """
                        const int N = 4;
                        int notas[N] = {8, 6, 10, 9};
                        int suma = 0;
                        for (int i = 0; i < N; i++) {
                            suma += notas[i];
                        }
                        cout << "Suma: " << suma << endl;""",
                        "Suma: 33"),
                new Seccion("ArrayList y vector",
                        "Son listas que crecen según se necesite. En Java se usa ArrayList (de java.util); en C++, "
                                + "vector (de <vector>).",
                        JAVA,
                        """
                        ArrayList<String> cursos = new ArrayList<>();
                        cursos.add("Java");
                        cursos.add("C++");
                        System.out.println(cursos.size());   // 2

                        // En C++:
                        // vector<string> cursos;
                        // cursos.push_back("Java");
                        // cout << cursos.size();""",
                        "2")));
        t.setErroresComunes(List.of(
                "Usar un índice igual o mayor que el tamaño del arreglo.",
                "Escribir <= notas.length en el for: el último índice válido es length - 1.",
                "Escribir ArrayList<int>: las colecciones de Java necesitan Integer, Double, etc."));

        Ejercicio e = new Ejercicio(106, "Declara el arreglo numeros con los valores 4, 8 y 15, y muestra su primer elemento.", "Arreglos");
        e.setTitulo("El primer elemento");
        e.setLenguaje(JAVA);
        e.setCodigoInicial("""
                public class Numeros {
                    public static void main(String[] args) {
                        // 1. Declara el arreglo numeros
                        // 2. Muestra el primer elemento

                    }
                }""");
        e.regla("int\\s*\\[\\s*\\]\\s*numeros",
                        "Declara el arreglo con int[] numeros.")
                .regla("int\\s*\\[\\s*\\]\\s*numeros\\s*=\\s*\\{\\s*4\\s*,\\s*8\\s*,\\s*15\\s*\\}\\s*;",
                        "Escribe los valores entre llaves y separados por comas: {4, 8, 15};")
                .regla("System\\.out\\.println\\s*\\(\\s*numeros\\s*\\[",
                        "Muestra un elemento con System.out.println(numeros[posición]);")
                .regla("System\\.out\\.println\\s*\\(\\s*numeros\\s*\\[\\s*0\\s*\\]\\s*\\)\\s*;",
                        "El primer elemento está en la posición 0: numeros[0].");
        e.setSalidaEsperada("4");
        e.setSolucion("""
                int[] numeros = {4, 8, 15};
                System.out.println(numeros[0]);""");
        e.setExplicacion("Los índices empiezan en 0, por eso numeros[0] es el primer valor: 4.");
        t.setEjercicio(e);
        return t;
    }

    // ---------------------------------------------------------------
    // GLOSARIO (15 conceptos)
    // ---------------------------------------------------------------
    private void cargarGlosario() {
        concepto("Algoritmo", "Lógica",
                "Conjunto ordenado y finito de pasos para resolver un problema.");
        concepto("Pseudocódigo", "Lógica",
                "Forma de escribir un algoritmo en lenguaje natural estructurado, antes de pasarlo a un lenguaje de programación.");
        concepto("Variable", "Lógica",
                "Espacio de memoria con nombre donde se guarda un dato que puede cambiar durante la ejecución.");
        concepto("Constante", "Lógica",
                "Valor que no cambia durante la ejecución. Se declara con final en Java y con const en C++.");
        concepto("Tipo de dato", "Lógica",
                "Clase de valor que guarda una variable: entero (int), decimal (double), carácter (char), lógico o texto.");
        concepto("Operador", "Lógica",
                "Símbolo que realiza una operación: aritmética (+, %), de comparación (==, >=) o lógica (&&, ||).");
        concepto("Condicional", "Lógica",
                "Estructura que ejecuta un bloque de código solo si se cumple una condición, como if, else o switch.");
        concepto("Ciclo", "Lógica",
                "Estructura que repite un bloque de código mientras se cumple una condición, como for, while o do-while.");
        concepto("Arreglo", "Lógica",
                "Estructura que guarda varios datos del mismo tipo en posiciones numeradas que empiezan en 0.");
        concepto("JVM", "Java",
                "Máquina Virtual de Java. Ejecuta el bytecode generado por el compilador, lo que permite usar el mismo programa en distintos sistemas.");
        concepto("Clase y objeto", "Java",
                "Una clase es el molde que define datos y comportamientos; un objeto es un ejemplar concreto creado a partir de ella.");
        concepto("System.out.println", "Java",
                "Instrucción de Java que muestra un valor en la consola y salta a la línea siguiente.");
        concepto("#include", "C++",
                "Directiva de C++ que agrega una biblioteca al programa, por ejemplo #include <iostream> para entrada y salida.");
        concepto("cout y cin", "C++",
                "Objetos de C++ para mostrar datos en consola (cout <<) y leer datos del teclado (cin >>).");
        concepto("Compilador", "Java y C++",
                "Programa que traduce el código fuente: javac genera bytecode para la JVM y g++ genera un ejecutable de C++.");
    }

    private void concepto(String termino, String categoria, String definicion) {
        glosario.put(termino, definicion);
        conceptos.add(Map.of("termino", termino, "categoria", categoria, "definicion", definicion));
    }

    // ---------------------------------------------------------------
    // CONSULTAS
    // ---------------------------------------------------------------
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

    public int contarSecciones() {
        int total = 0;
        for (Tema t : temas) {
            total += t.getSecciones().size();
        }
        return total;
    }

    /** Término y definición, en el orden del glosario. */
    public Map<String, String> obtenerGlosario() {
        return glosario;
    }

    /** Conceptos con las claves termino, categoria y definicion. */
    public List<Map<String, String>> obtenerConceptos() {
        return conceptos;
    }

    /** Conceptos cuyo término, categoría o definición contienen el texto (sin distinguir mayúsculas). */
    public List<Map<String, String>> buscarConceptos(String texto) {
        if (texto == null || texto.isBlank()) {
            return conceptos;
        }
        String q = texto.trim().toLowerCase();
        List<Map<String, String>> encontrados = new ArrayList<>();
        for (Map<String, String> c : conceptos) {
            if (c.get("termino").toLowerCase().contains(q)
                    || c.get("categoria").toLowerCase().contains(q)
                    || c.get("definicion").toLowerCase().contains(q)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }
}
