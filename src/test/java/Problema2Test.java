import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Casos de prueba diseñados en el Paso 2 para calcularBeca. */
class Problema2Test {

    private final Problema2 problema = new Problema2();

    private void comprobar(double nota, double renta, double distancia, double discapacidad,
            int hermanos, String esperado) {
        Estudiante e = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
        assertEquals(esperado, problema.calcularBeca(e));
    }

    // Each use: cada valor al menos una vez
    @ParameterizedTest(name = "[{index}] nota={0} renta={1} dist={2} disc={3} hermanos={4} -> {5}")
    @CsvSource({
        "-1, -1, -1, -1, -1, Sin beca",
        "4.9, 0, 0, 0, 0, Sin beca",
        "5, 14999, 50, 32, 3, Beca de Familia Numerosa",
        "6.5, 15000, 51, 33, 2, Beca de Residencia",
        "8.4, 19999, -1, 100, -1, Beca de Inclusión",
        "8.5, 20000, 0, 101, 0, Beca de Excelencia",
        "10, 29999, 50, 32, 2, Beca de Excelencia",
        "11, 30000, 51, 33, 3, Beca de Inclusión"
    })
    void eachUse(double nota, double renta, double distancia, double discapacidad,
            int hermanos, String esperado) {
        comprobar(nota, renta, distancia, discapacidad, hermanos, esperado);
    }

    // Pairwise: las 352 parejas de valores
    @ParameterizedTest(name = "[{index}] nota={0} renta={1} dist={2} disc={3} hermanos={4} -> {5}")
    @CsvSource({
        "-1, -1, -1, -1, -1, Sin beca",
        "-1, 0, 0, 32, 3, Sin beca",
        "-1, 14999, 50, 100, 2, Sin beca",
        "-1, 15000, 51, -1, 0, Sin beca",
        "-1, 19999, -1, 33, 3, Sin beca",
        "-1, 20000, 0, 0, -1, Sin beca",
        "-1, 29999, 50, 0, 0, Sin beca",
        "-1, 30000, 51, 101, 2, Sin beca",
        "4.9, -1, 0, 0, 0, Sin beca",
        "4.9, 0, -1, 33, 2, Sin beca",
        "4.9, 14999, 51, 101, 3, Sin beca",
        "4.9, 15000, 50, 0, -1, Sin beca",
        "4.9, 19999, 0, 32, 2, Sin beca",
        "4.9, 20000, -1, -1, 0, Sin beca",
        "4.9, 29999, 51, -1, -1, Sin beca",
        "4.9, 30000, 50, 100, 3, Sin beca",
        "5, -1, 50, 32, 2, Sin beca",
        "5, 0, 51, -1, 0, Sin beca",
        "5, 14999, -1, -1, -1, Sin beca",
        "5, 15000, 0, 100, 3, Beca de Inclusión",
        "5, 19999, 50, 0, 0, Sin beca",
        "5, 20000, 51, 33, 2, Beca de Inclusión",
        "5, 29999, -1, 101, 3, Beca de Inclusión",
        "5, 30000, 0, 0, -1, Sin beca",
        "6.5, -1, 51, 33, 3, Beca de Residencia",
        "6.5, 0, 50, 0, -1, Sin beca",
        "6.5, 14999, 0, 0, 0, Sin beca",
        "6.5, 15000, -1, 101, 2, Beca de Inclusión",
        "6.5, 19999, 51, -1, -1, Beca de Residencia",
        "6.5, 20000, 50, 32, 3, Sin beca",
        "6.5, 29999, 0, 100, 2, Beca de Inclusión",
        "6.5, 30000, -1, -1, 0, Sin beca",
        "8.4, -1, -1, 100, -1, Beca de Inclusión",
        "8.4, 0, 0, -1, 3, Beca de Familia Numerosa",
        "8.4, 14999, 50, -1, 2, Sin beca",
        "8.4, 15000, 51, 32, 0, Beca de Residencia",
        "8.4, 19999, -1, 0, 3, Sin beca",
        "8.4, 20000, 0, 101, -1, Beca de Inclusión",
        "8.4, 29999, 50, 33, 0, Beca de Inclusión",
        "8.4, 30000, 51, 0, 2, Sin beca",
        "8.5, -1, 0, 101, 0, Beca de Excelencia",
        "8.5, 0, -1, 0, 2, Beca de Excelencia",
        "8.5, 14999, 51, 0, 3, Beca de Excelencia",
        "8.5, 15000, 50, 33, -1, Beca de Excelencia",
        "8.5, 19999, 0, -1, 2, Beca de Excelencia",
        "8.5, 20000, -1, 100, 0, Beca de Excelencia",
        "8.5, 29999, 51, 32, -1, Beca de Excelencia",
        "8.5, 30000, 50, -1, 3, Sin beca",
        "10, -1, 50, -1, 2, Beca de Excelencia",
        "10, 0, 51, 100, 0, Beca de Excelencia",
        "10, 14999, -1, 32, -1, Beca de Excelencia",
        "10, 15000, 0, -1, 3, Beca de Excelencia",
        "10, 19999, 50, 101, 0, Beca de Excelencia",
        "10, 20000, 51, 0, 2, Beca de Excelencia",
        "10, 29999, -1, 0, 3, Beca de Excelencia",
        "10, 30000, 0, 33, -1, Beca de Inclusión",
        "11, -1, 51, 0, 3, Beca de Excelencia",
        "11, 0, 50, 101, -1, Beca de Excelencia",
        "11, 14999, 0, 33, 0, Beca de Excelencia",
        "11, 15000, -1, 0, 2, Beca de Excelencia",
        "11, 19999, 51, 100, -1, Beca de Excelencia",
        "11, 20000, 50, -1, 3, Beca de Excelencia",
        "11, 29999, 0, -1, 2, Beca de Excelencia",
        "11, 30000, -1, 32, 0, Sin beca"
    })
    void pairwise(double nota, double renta, double distancia, double discapacidad,
            int hermanos, String esperado) {
        comprobar(nota, renta, distancia, discapacidad, hermanos, esperado);
    }

    // Cobertura de decisiones y MC/DC (ambas tablas usan los mismos casos). La condicion nota < 8.5 de Residencia no se puede independizar
    @ParameterizedTest(name = "[{index}] nota={0} renta={1} dist={2} disc={3} hermanos={4} -> {5}")
    @CsvSource({
        "8.4, 25000, 0, 0, 0, Sin beca",
        "9, 30000, 0, 0, 0, Sin beca",
        "9, 25000, 0, 0, 0, Beca de Excelencia",
        "6.4, 18000, 60, 0, 0, Sin beca",
        "7, 20000, 60, 0, 0, Sin beca",
        "7, 18000, 50, 0, 0, Sin beca",
        "7, 18000, 60, 0, 0, Beca de Residencia",
        "4.9, 12000, 0, 0, 3, Sin beca",
        "5.5, 15000, 0, 0, 3, Sin beca",
        "5.5, 12000, 0, 0, 2, Sin beca",
        "5.5, 12000, 0, 0, 3, Beca de Familia Numerosa",
        "5.5, 30000, 0, 32, 0, Sin beca",
        "4.9, 30000, 0, 33, 0, Sin beca",
        "5.5, 30000, 0, 33, 0, Beca de Inclusión"
    })
    void decisionesYMcdc(double nota, double renta, double distancia, double discapacidad,
            int hermanos, String esperado) {
        comprobar(nota, renta, distancia, discapacidad, hermanos, esperado);
    }
}
