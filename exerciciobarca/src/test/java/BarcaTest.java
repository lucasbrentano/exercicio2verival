import com.vev.Barca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BarcaTest {

    @Test
        // Caso 0: tentar ocupar um assento inválido
    void deveRetornar0QuandoAssentoForInvalido() {
        Barca barca = new Barca();
        assertEquals(0, barca.ocupaLugar("FXXA01")); // Identificador de assento inválido
        assertEquals(0, barca.ocupaLugar("F01A20")); // assento fora do range
        assertEquals(0, barca.ocupaLugar("F61A01")); // fila fora do range
    }

    @Test
        // Caso 1: tentar ocupar um assento válido
    void deveRetornar1QuandoAssentoOcupado() {
        Barca barca = new Barca();
        barca.ocupaLugar("F01A01"); // Ocupa o assento F
        barca.ocupaLugar("F30A15");
        assertEquals(1, barca.ocupaLugar("F01A01")); // Assento já ocupado
        assertEquals(1, barca.ocupaLugar("F30A15")); // Assento já ocupado
    }

    @Test
        // Caso 1: tentar ocupar um assento em uma fila maior que 20 quando há até 100 passageiros
    void deveRetornar1QuandoAte100PassageirosEFilaMaiorQue20DentroDoRegex() {
        Barca barca = new Barca();
        for (int i = 0; i < 100; i++) {
            barca.ocupaLugar("F10A" + String.format("%02d", i % 20));
        }
        assertEquals(1, barca.ocupaLugar("F21A01")); // fila 21, assento 01
        assertEquals(1, barca.ocupaLugar("F30A05")); // fila 30, assento 05
        assertEquals(1, barca.ocupaLugar("F58A18")); // fila 58, assento 19
    }
}


