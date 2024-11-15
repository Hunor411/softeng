import edu.bbte.softeng.dhim2228.model.Invoice;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class InvoiceTest {
    @Test
    public void testCalculateTax() {
        Invoice invoice = new Invoice(1, 12);

        invoice.calculateTax(0.2);

        assertEquals(0.2, invoice.getTax());
    }
}
