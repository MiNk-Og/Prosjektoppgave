package no.hvl.dat100.javel.oppgave4;

import no.hvl.dat100.javel.oppgave3.Customer;

public class Customers {

    private Customer[] customers;

    // a) Complete constructor
    public Customers(int size) {

        customers = new Customer[size];

    }

    // b) count number of non-null references
    public int countNonNull() {

        int count = 0;

        for (Customer customer : customers) {
            if (customer != null) {
                count++;
            }
        }

        return count;
    }

    // c) return reference to customer with given id (if exists)
    public Customer getCustomer(int customer_id) {

        boolean funnet = false;
        Customer c = null;

        int index = 0;
        while (!funnet && index < customers.length) {
            Customer current = customers[index];
            if (current != null && current.getCustomerId() == customer_id) {
                funnet = true;
                c = current;
            }
            index++;
        }

        return c;
    }

    // d) add a customer to the reference table
    public boolean addCustomer(Customer c) {

        boolean inserted = false;

        if (c == null) {
            return false;
        }

        for (int index = 0; index < customers.length && !inserted; index++) {
            if (customers[index] == null) {
                customers[index] = c;
                inserted = true;
            }
        }

        return inserted;
    }

    // e) remove customer with given id from reference table
    public Customer removeCustomer(int customer_id) {

        boolean deleted = false;
        Customer c = null;

        for (int index = 0; index < customers.length && !deleted; index++) {
            Customer current = customers[index];
            if (current != null && current.getCustomerId() == customer_id) {
                c = current;
                customers[index] = null;
                deleted = true;
            }
        }

        return c;
    }

    // f) return reference table with all customers
    public Customer[] getCustomers() {

        Customer[] customers = null;

        customers = this.customers;

        return customers;
    }
}
