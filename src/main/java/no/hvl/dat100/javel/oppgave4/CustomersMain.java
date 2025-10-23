package no.hvl.dat100.javel.oppgave4;

import no.hvl.dat100.javel.oppgave3.Customer;
import no.hvl.dat100.javel.oppgave3.PowerAgreementType;

public class CustomersMain {

    public static void main(String[] args) {

        System.out.println("==============");
        System.out.println("OPPGAVE 4");
        System.out.println("==============");

        Customers registry = new Customers(5);

        Customer alpha = new Customer("Per Hansen", "per.hansen@example.com", 2001, PowerAgreementType.SPOTPRICE);
        Customer beta = new Customer("Lise Olsen", "lise.olsen@example.com", 2002, PowerAgreementType.POWERSUPPORT);

        boolean addedAlpha = registry.addCustomer(alpha);
        boolean addedBeta = registry.addCustomer(beta);
        System.out.printf("La til Per? %b%n", addedAlpha);
        System.out.printf("La til Lise? %b%n", addedBeta);

        System.out.printf("Antall kunder: %d%n", registry.countNonNull());

        Customer lookup = registry.getCustomer(2002);
        System.out.println("Fant kunde 2002: " + lookup);

        Customer removed = registry.removeCustomer(2001);
        System.out.println("Fjernet kunde 2001: " + removed);

        System.out.printf("Antall kunder etter sletting: %d%n", registry.countNonNull());

        System.out.println("Liste over kunder i registeret:");
        for (Customer customer : registry.getCustomers()) {
            if (customer != null) {
                System.out.println(customer);
            }
        }

    }
}
