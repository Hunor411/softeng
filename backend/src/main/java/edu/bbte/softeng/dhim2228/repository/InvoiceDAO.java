package edu.bbte.softeng.dhim2228.repository;

import edu.bbte.softeng.dhim2228.model.Invoice;

import java.util.List;

public interface InvoiceDAO {
    void create(Invoice invoice);

    void delete(Long id);

    void update(Long id, Invoice invoice);

    List<Invoice> getAllInvoices();
}
