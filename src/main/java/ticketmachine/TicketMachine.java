package ticketmachine;

/**
 * TicketMachine models a naive ticket machine that issues flat-fare tickets.
 * The price of a ticket is specified via the constructor.
 *
 * @author David J. Barnes and Michael Kolling
 * @version 2006.03.30
 */
public class TicketMachine {

    // The price of a ticket from this machine.
    private final int price;

    // The amount of money entered by a customer so far.
    private int balance;

    // The total amount of money collected by this machine.
    private int total;

    /**
     * Create a machine that issues tickets of the given price.
     *
     * @param ticketCost the price of a ticket
     */
    public TicketMachine(int ticketCost) {
        // Test de validité du paramètre
        if (ticketCost <= 0) {
            throw new IllegalArgumentException("Ticket price must be positive");
        }
        price = ticketCost;
        balance = 0;
        total = 0;
    }

    /**
     * Return the price of a ticket.
     */
    public int getPrice() {
        return price;
    }

    /**
     * Return the total amount collected by the machine.
     */
    public int getTotal() {
        return total;
    }

    /**
     * Return the amount of money already inserted.
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Receive an amount of money in cents from a customer.
     */
    public void insertMoney(int amount) {
        balance = balance + amount;
    }

    /**
     * Refunds the balance to customer.
     */
    public int refund() {
        System.out.println("Je vous rends : " + balance + " centimes");
        return balance;
    }

    /**
     * Print a ticket.
     *
     * @return vrai si le ticket a été imprimé, faux sinon
     */
    public boolean printTicket() {

        // Vérifier que le montant inséré est suffisant
        if (balance >= price) {

            // Simulate the printing of a ticket.
            System.out.println("##################");
            System.out.println("# The BlueJ Line");
            System.out.println("# Ticket");
            System.out.println("# " + price + " cents.");
            System.out.println("##################");
            System.out.println();

            return true;
        }

        return false;
    }
}