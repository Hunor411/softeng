package edu.bbte.softeng.dhim2228.service.implementation;

import edu.bbte.softeng.dhim2228.model.Invoice;
import edu.bbte.softeng.dhim2228.repository.InvoiceDAO;
import edu.bbte.softeng.dhim2228.repository.inmemory.InmemoryInvoice;
import edu.bbte.softeng.dhim2228.service.InvoiceService;

import java.util.List;

public class InvoiceServiceImpl implements InvoiceService {
    InvoiceDAO invoiceDAO;

    public InvoiceServiceImpl() {
        invoiceDAO = new InmemoryInvoice();
    }

    @Override
    public void create(Invoice invoice) {
        invoiceDAO.create(invoice);
    }

    @Override
    public void delete(Long id) {
        invoiceDAO.delete(id);
    }

    @Override
    public void update(Long id, Invoice invoice) {
        invoiceDAO.update(id, invoice);
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceDAO.getAllInvoices();
    }
}
