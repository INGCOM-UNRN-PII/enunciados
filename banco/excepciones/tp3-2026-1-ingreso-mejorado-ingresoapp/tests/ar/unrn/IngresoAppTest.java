package ar.unrn;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/**
 * Conjunto de casos de prueba para IngresoApp.
 * Prueba los métodos obtieneEntero con y sin rango.
 */
@DisplayName("Tests para IngresoApp")
class IngresoAppTest {


    /// Parámetros comunes a las pruebas.
    private static final int INTENTOS_PRUEBA = 3;
    private static final int VALOR_MINIMO = 1;
    private static final int VALOR_MAXIMO = 100;
    /// Para guardar el System.in y hacer las cosas bien.
    private InputStream entradaOriginal;

    /**
     * Guarda la entrada estándar original antes de cada test.
     * Que es y que hace lo vamos a ver con archivos.
     */
    @BeforeEach
    void setUp() {
        entradaOriginal = System.in;
    }

    /**
     * Restaura la entrada estándar después de cada test.
     * Que es y que hace lo vamos a ver con archivos.
     */
    @AfterEach
    void tearDown() {
        System.setIn(entradaOriginal);
    }

    /**
     * Simula entrada del usuario para testing.
     *
     * @param datos datos a simular como entrada
     */
    private void simularEntrada(String datos) {
        ByteArrayInputStream entrada = new ByteArrayInputStream(datos.getBytes());
        System.setIn(entrada);
    }

    /**
     * Prueba obtieneEntero cuando el usuario ingresa un entero
     * válido en el primer intento.
     */
    @Test
    @DisplayName("obtieneEntero con entrada válida en primer intento")
    void testObtieneEnteroConEntradaValidaPrimerIntento() {
        simularEntrada("42\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con entrada válida");
        }

        Assertions.assertEquals(42, resultado,
                "Debe retornar el numero ingresado");
    }

    /**
     * Prueba obtieneEntero cuando el usuario ingresa un entero
     * negativo válido.
     */
    @Test
    @DisplayName("obtieneEntero con numero negativo válido")
    void testObtieneEnteroConNumeroNegativo() {
        simularEntrada("-15\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con numero negativo");
        }

        Assertions.assertEquals(-15, resultado,
                "Debe retornar el numero negativo ingresado");
    }

    /**
     * Prueba obtieneEntero cuando el usuario ingresa cero.
     */
    @Test
    @DisplayName("obtieneEntero con cero")
    void testObtieneEnteroConCero() {
        simularEntrada("0\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con cero");
        }

        Assertions.assertEquals(0, resultado,
                "Debe retornar cero cuando se ingresa cero");
    }

    /**
     * Prueba obtieneEntero cuando el usuario ingresa texto inválido
     * primero y luego un entero válido.
     */
    @Test
    @DisplayName("obtieneEntero con entrada inválida seguida de válida")
    void testObtieneEnteroConEntradaInvalidaLuegoValida() {
        simularEntrada("abc\n123\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción tras reintento exitoso");
        }

        Assertions.assertEquals(123, resultado,
                "Debe retornar el numero válido tras entrada inválida");
    }

    /**
     * Prueba obtieneEntero cuando el usuario ingresa multiples
     * entradas inválidas antes de una válida.
     */
    @Test
    @DisplayName("obtieneEntero con dos entradas inválidas y una válida")
    void testObtieneEnteroConDosInvalidasUnaValida() {
        simularEntrada("texto\n3.14\n50\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción en tercer intento");
        }

        Assertions.assertEquals(50, resultado,
                "Debe retornar el entero válido del tercer intento");
    }

    /**
     * Prueba obtieneEntero cuando el usuario agota todos los intentos
     * con entradas inválidas.
     */
    @Test
    @DisplayName("obtieneEntero cuando se agotan intentos lanza excepción")
    void testObtieneEnteroCuandoSeAgotanIntentosLanzaExcepcion() {
        simularEntrada("abc\nxyz\n123.45\n");


        try {
            IngresoApp.obtieneEntero("Ingrese numero:", INTENTOS_PRUEBA);
            Assertions.fail("Debe lanzar NoMasIntentosException cuando se agotan intentos");
        } catch (NoMasIntentosException e) {
            String mensajeExcepcion = e.getMessage();
            Assertions.assertNotNull(mensajeExcepcion,
                    "El mensaje de la excepción no debe ser null");
            String mensajeEsperado = "Se agotaron los intentos";
            Assertions.assertTrue(mensajeExcepcion.contains(mensajeEsperado),
                    "El mensaje debe indicar que se agotaron los intentos");
        }
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * un valor dentro del rango en el primer intento.
     */
    @Test
    @DisplayName("obtieneEntero con rango y valor válido primer intento")
    void testObtieneEnteroConRangoYValorValidoPrimerIntento() {
        simularEntrada("50\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con valor en rango");
        }

        Assertions.assertEquals(50, resultado,
                "Debe retornar el valor dentro del rango");
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * el valor mínimo del rango.
     */
    @Test
    @DisplayName("obtieneEntero con rango y valor mínimo")
    void testObtieneEnteroConRangoYValorMinimo() {
        simularEntrada("1\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con valor mínimo");
        }

        Assertions.assertEquals(VALOR_MINIMO, resultado,
                "Debe aceptar el valor mínimo del rango");
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * el valor máximo del rango.
     */
    @Test
    @DisplayName("obtieneEntero con rango y valor máximo")
    void testObtieneEnteroConRangoYValorMaximo() {
        simularEntrada("100\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con valor máximo");
        }

        Assertions.assertEquals(VALOR_MAXIMO, resultado,
                "Debe aceptar el valor máximo del rango");
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * un valor menor al mínimo seguido de un valor válido.
     */
    @Test
    @DisplayName("obtieneEntero con rango con valor menor y luego válido")
    void testObtieneEnteroConRangoConValorMenorLuegoValido() {
        simularEntrada("0\n50\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción en segundo intento");
        }

        Assertions.assertEquals(50, resultado,
                "Debe retornar el valor válido tras valor fuera de rango");
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * un valor mayor al máximo seguido de un valor válido.
     */
    @Test
    @DisplayName("obtieneEntero con rango con valor mayor y luego válido")
    void testObtieneEnteroConRangoConValorMayorLuegoValido() {
        simularEntrada("101\n75\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción en segundo intento");
        }

        Assertions.assertEquals(75, resultado,
                "Debe retornar el valor válido tras valor mayor al máximo");
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * texto inválido y luego un valor en rango.
     */
    @Test
    @DisplayName("obtieneEntero con rango con texto y luego válido")
    void testObtieneEnteroConRangoConTextoLuegoValido() {
        simularEntrada("abc\n25\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción tras entrada válida");
        }

        Assertions.assertEquals(25, resultado,
                "Debe retornar el valor válido tras texto inválido");
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * valores fuera de rango multiples veces y agota intentos.
     */
    @Test
    @DisplayName("obtieneEntero con rango cuando se agotan intentos")
    void testObtieneEnteroConRangoCuandoSeAgotanIntentos() {
        simularEntrada("0\n-10\n200\n");

        try {
            IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
            Assertions.fail("Debe lanzar NoMasIntentosException cuando se agotan");
        } catch (NoMasIntentosException e) {
            String mensajeExcepcion = e.getMessage();

            Assertions.assertNotNull(mensajeExcepcion,
                    "El mensaje de la excepción no debe ser null");
            String mensajeEsperado = "Se agotaron los intentos";
            Assertions.assertTrue(mensajeExcepcion.contains(mensajeEsperado),
                    "El mensaje debe indicar que se agotaron los intentos");
        }
    }

    /**
     * Prueba obtieneEntero con rango cuando el usuario ingresa
     * combinación de texto inválido y valores fuera de rango.
     */
    @Test
    @DisplayName("obtieneEntero con rango con texto y fuera de rango")
    void testObtieneEnteroConRangoConTextoYFueraRango() {
        simularEntrada("texto\n150\n-5\n");

        try {
            IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
            Assertions.fail("Debe lanzar excepción con entradas inválidas");
        } catch (NoMasIntentosException e) {
            String mensajeExcepcion = e.getMessage();

            Assertions.assertNotNull(mensajeExcepcion,
                    "El mensaje de la excepción no debe ser null");
            String mensajeEsperado = "rango";
            Assertions.assertTrue(mensajeExcepcion.contains(mensajeEsperado),
                    "El mensaje debe mencionar el rango");
        }
    }

    /**
     * Prueba obtieneEntero con rango usando valores negativos como rango.
     */
    @Test
    @DisplayName("obtieneEntero con rango negativo válido")
    void testObtieneEnteroConRangoNegativoValido() {
        simularEntrada("-50\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, -100, -10);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con rango negativo");
        }

        Assertions.assertEquals(-50, resultado,
                "Debe aceptar valores en rango negativo");
    }

    /**
     * Prueba obtieneEntero con rango de un solo valor posible.
     */
    @Test
    @DisplayName("obtieneEntero con rango de un solo valor")
    void testObtieneEnteroConRangoDeUnSoloValor() {
        simularEntrada("5\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, 5, 5);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción con rango unitario");
        }

        Assertions.assertEquals(5, resultado,
                "Debe aceptar el único valor válido del rango");
    }

    /**
     * Prueba obtieneEntero con rango cuando valor fuera precede a válido
     * en el límite del número de intentos.
     */
    @Test
    @DisplayName("obtieneEntero con rango exitoso en ultimo intento")
    void testObtieneEnteroConRangoExitosoEnUltimoIntento() {
        simularEntrada("200\n0\n50\n");
        int resultado = 0;

        try {
            resultado = IngresoApp.obtieneEntero("Ingrese numero:",
                    INTENTOS_PRUEBA, VALOR_MINIMO, VALOR_MAXIMO);
        } catch (NoMasIntentosException e) {
            Assertions.fail("No debería lanzar excepción en ultimo intento");
        }

        Assertions.assertEquals(50, resultado,
                "Debe retornar el valor válido ingresado en ultimo intento");
    }
}
