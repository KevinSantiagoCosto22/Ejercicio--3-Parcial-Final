import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class OrderTest {

    // -------------------------------
    // POLIMORFISMO
    // -------------------------------

    @Test
    void polimorfismoCalculateTotal() {
        Order[] orders = new Order[] {
            new StandardOrder("Juan", 100),
            new ExpressOrder("Ana", 100, 20)
        };

        assertEquals(105.0, orders[0].calculateTotal()); // 100 * 1.05
        assertEquals(125.0, orders[1].calculateTotal()); // 100 * 1.05 + 20
    }

    @Test
    void totalesDeStandardYExpressNoSonIguales() {
        Order a = new StandardOrder("Juan", 200);
        Order b = new ExpressOrder("Juan", 200, 50);

        assertNotEquals(a.calculateTotal(), b.calculateTotal());
    }

    // -------------------------------
    // EXCEPCIONES
    // -------------------------------

    @Test
    void amountNoPuedeSerCeroONegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new StandardOrder("Juan", 0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new StandardOrder("Juan", -10);
        });
    }

    @Test
    void expressFeeNegativaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ExpressOrder("Ana", 100, -5);
        });
    }

    // -------------------------------
    // INVARIANTES
    // -------------------------------

    @Test
    void totalSiempreMayorAmount() {
        Order std = new StandardOrder("Juan", 100);
        Order exp = new ExpressOrder("Ana", 100, 10);

        assertTrue(std.calculateTotal() > std.getAmount());
        assertTrue(exp.calculateTotal() > exp.getAmount());
    }

    // -------------------------------
    // PRUEBA ADICIONAL
    // -------------------------------

    @Test
    void dosStandardOrderIgualesDanElMismoTotal() {
        StandardOrder a = new StandardOrder("Juan", 150);
        StandardOrder b = new StandardOrder("Juan", 150);

        assertEquals(a.calculateTotal(), b.calculateTotal());
    }
}
