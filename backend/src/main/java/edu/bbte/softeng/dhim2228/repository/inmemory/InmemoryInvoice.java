package edu.bbte.softeng.dhim2228.repository.inmemory;

import edu.bbte.softeng.dhim2228.model.Invoice;
import edu.bbte.softeng.dhim2228.repository.InvoiceDAO;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
public class InmemoryInvoice implements InvoiceDAO {
    private final Map<Long, Invoice> invoices = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(0);

    @Override
    public void create(Invoice invoice) {
        try {
            long id = counter.incrementAndGet();
            invoice.setInvoiceId(id);
            invoices.put(id, invoice);
            log.info("Invoice created: {}", invoice);
        } catch (Exception e) {
            log.error("Invoice issued");
        }
    }

    @Override
    public void update(Long id, Invoice invoice) {
        if (invoices.containsKey(id)) {
            invoices.put(id, invoice);
        } else {
            System.out.println("Invoice not found: " + id);
        }
    }

    @Override
    public void delete(Long id) {
        invoices.remove(id);
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return new ArrayList<>(invoices.values());
    }
}
