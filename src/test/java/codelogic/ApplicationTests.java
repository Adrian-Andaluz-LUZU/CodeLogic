package codelogic;

import codelogic.model.Ejercicio;
import codelogic.model.Resultado;
import codelogic.model.Tema;
import codelogic.service.EvaluacionService;
import codelogic.service.PracticaService;
import codelogic.service.TemaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ApplicationTests {

	@Autowired
	private TemaService temaService;

	@Autowired
	private PracticaService practicaService;

	@Autowired
	private EvaluacionService evaluacionService;

	@Test
	void contextLoads() {
	}

	@Test
	void hayCantidadesPedidas() {
		assertEquals(6, temaService.obtenerTemas().size());
		assertEquals(10, evaluacionService.totalPreguntas());
		assertEquals(15, temaService.obtenerConceptos().size());
		for (Tema t : temaService.obtenerTemas()) {
			assertEquals(4, t.getSecciones().size(), "El módulo " + t.getId() + " debe tener 4 temas");
		}
	}

	@Test
	void cadaSolucionEsCorrectaYElCodigoInicialNo() {
		List<Ejercicio> ejercicios = new ArrayList<>(practicaService.obtenerRetos());
		for (Tema t : temaService.obtenerTemas()) {
			ejercicios.add(t.getEjercicio());
		}
		for (Ejercicio e : ejercicios) {
			Resultado bien = practicaService.comprobar(e, e.getSolucion());
			assertTrue(bien.isEsCorrecto(), e.getTitulo() + ": la solución no pasa -> " + bien.getMensaje());
			assertEquals(e.getSalidaEsperada(), bien.getSalida());

			Resultado inicial = practicaService.comprobar(e, e.getCodigoInicial());
			assertFalse(inicial.isEsCorrecto(), e.getTitulo() + ": el código inicial no debería pasar");
		}
	}

	@Test
	void laSolucionDentroDelProgramaCompletoTambienPasa() {
		for (Tema t : temaService.obtenerTemas()) {
			Ejercicio e = t.getEjercicio();
			String completo = e.getCodigoInicial().replace("\n\n    ", "\n" + e.getSolucion() + "\n    ");
			assertTrue(practicaService.comprobar(e, completo).isEsCorrecto(), e.getTitulo());
		}
	}

	@Test
	void errorDaPistaSinRevelarSolucion() {
		Ejercicio reto = practicaService.obtenerReto(2);
		Resultado r = practicaService.comprobar(reto, "String nombre = \"Ana\"; cout << nombre;");
		assertFalse(r.isEsCorrecto());
		assertTrue(r.getMensaje().contains("minúscula"));
	}

	@Test
	void losComentariosNoCuentanComoCodigo() {
		Ejercicio reto = practicaService.obtenerReto(3);
		Resultado r = practicaService.comprobar(reto, "// System.out.println(\"Bienvenido a CodeLogic\");");
		assertFalse(r.isEsCorrecto());
	}

	@Test
	void calificacionDeLaEvaluacion() {
		List<String> correctas = new ArrayList<>();
		for (int i = 0; i < evaluacionService.totalPreguntas(); i++) {
			correctas.add(evaluacionService.obtenerPregunta(i).getRespuestaCorrecta());
		}
		assertEquals(10, evaluacionService.calificar(correctas));
		assertEquals(10.0, evaluacionService.notaSobreDiez(10));
		assertEquals(7.0, evaluacionService.notaSobreDiez(7));
	}

	@Test
	void busquedaEnElGlosario() {
		assertEquals("JVM", temaService.buscarConceptos("jvm").get(0).get("termino"));
		assertTrue(temaService.buscarConceptos("c++").size() >= 2);
		assertEquals(15, temaService.buscarConceptos("").size());
	}
}
