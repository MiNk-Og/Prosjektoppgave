package no.hvl.dat100.javel.oppgave5;

import no.hvl.dat100.javel.oppgave3.Customer;
import no.hvl.dat100.javel.oppgave3.PowerAgreementType;
import no.hvl.dat100.javel.oppgave2.MonthPowerData;

public class InvoiceMain {

    public static void main(String[] args) {

        System.out.println("==============");
        System.out.println("OPPGAVE 5");
        System.out.println("==============");

        Customer c1 = new Customer("Kari Nordmann", "kari.nordmann@example.com", 3001, PowerAgreementType.POWERSUPPORT);
        Customer c2 = new Customer("Per Olsen", "per.olsen@example.com", 3002, PowerAgreementType.NORGESPRICE);
        Customer c3 = new Customer("Eva Hansen", "eva.hansen@example.com", 3003, PowerAgreementType.SPOTPRICE);

        double[][] prices = MonthPowerData.powerprices_month;

        Invoice januaryKari = new Invoice(c1, "Januar", CustomerPowerUsageData.usage_month_customer1, prices);
        Invoice januaryPer = new Invoice(c2, "Januar", CustomerPowerUsageData.usage_month_customer2, prices);
        Invoice januaryEva = new Invoice(c3, "Januar", CustomerPowerUsageData.usage_month_customer3, prices);

        Invoice[] invoices = {januaryKari, januaryPer, januaryEva};
        Invoices.processInvoices(invoices);

    }
}
