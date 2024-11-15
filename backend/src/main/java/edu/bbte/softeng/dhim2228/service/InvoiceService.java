package edu.bbte.softeng.dhim2228.service;

import edu.bbte.softeng.dhim2228.model.Invoice;

import java.util.List;

public interface InvoiceService {
    void create(Invoice invoice);

    void delete(Long id);

    void update(Long id, Invoice invoice);

    List<Invoice> getAllInvoices();
}
