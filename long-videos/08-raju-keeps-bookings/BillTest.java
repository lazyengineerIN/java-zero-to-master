import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BillTest {

    @Test
    void oneSeatCosts950() {
        assertEquals(950, Bill.total(1));
    }

    @Test
    void twoSeatsCost1850() {
        assertEquals(1850, Bill.total(2));
    }

    @Test
    void zeroSeatsIsAnError() {
        assertThrows(IllegalArgumentException.class, () -> Bill.total(0));
    }
}
