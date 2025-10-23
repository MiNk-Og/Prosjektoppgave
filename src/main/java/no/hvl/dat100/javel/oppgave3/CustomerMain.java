package no.hvl.dat100.javel.oppgave3;

public class CustomerMain {

    public static void main(String[] args) {

        System.out.println("==============");
        System.out.println("OPPGAVE 3");
        System.out.println("==============");

        Customer customer = new Customer("Ola Nordmann", "ola.nordmann@example.com", 1001, PowerAgreementType.SPOTPRICE);

        System.out.println(customer);
        System.out.printf("Navn: %s%n", customer.getName());
        System.out.printf("E-post: %s%n", customer.getEmail());
        System.out.printf("Kunde-ID: %d%n", customer.getCustomerId());
        System.out.printf("Avtaletype: %s%n", customer.getAgreement());

        customer.setName("Ola K. Nordmann");
        customer.setAgreement(PowerAgreementType.NORGESPRICE);
        System.out.println("Etter oppdatering:");
        System.out.println(customer);

    }
}
