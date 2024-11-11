package edu.bbte.softeng.dhim2228.model;

public class Invoice {
    private Long invoiceId;
    private double amount;
    private double tax;

    public Invoice(double amount, double tax) {
        this.amount = amount;
        this.tax = tax;
    }

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public void calculateTax(double taxRate) {
        this.tax = this.amount * taxRate;
    }

    @Override
    public String toString() {
        return "Invoice {"
                + "\tinvoiceId = " + invoiceId + "\n"
                + "\tamount = " + amount + "\n"
                + "tax = " + tax + "\n"
                + '}';
    }
}

