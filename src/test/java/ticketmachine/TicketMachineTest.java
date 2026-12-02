package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

@Test
// S3 : on n’imprime pas le ticket si le montant inséré est insuffisant
void dontPrintIfInsufficient() {
    //Given : Machine vide, prix 50ctm
    //When : Insert 49ctm
    machine.insertMoney(PRICE-1);
    //Then : n'imprime pas de ticket
    assertFalse(machine.printTicket(), "On a pu imprimer le ticket alors que le montant est insuffisant");
}

@Test
	//S4 :  on imprime le ticket si le montant inséré est suffisant
	void printIfSufficient() {
		//Given : Machine vide, prix 50 ctm
		//When : insert 50
		machine.insertMoney(PRICE);
		//Then : imprime de ticket
		assertTrue(machine.printTicket(), "Le ticket ne s'imprime pas alors que le montant est sufisant");

	}


	
}
