package nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		ContoBancario mioCB = new ContoBancario();
		
		mioCB.nome = "Michele";
		mioCB.cognome = "Jackson";
		mioCB.intestatario();
		mioCB.saldo = 1000;
		mioCB.saldoIniziale();
		mioCB.versa = 500;
		mioCB.versamento();
		mioCB.saldoAggiornato1();
		mioCB.preleva = 200;
		mioCB.prelievo();
		mioCB.saldoAggiornato2();
		mioCB.tassoInteresse = 3;
		mioCB.interessi();
		
		ContoBancario mioCB1 = new ContoBancario();
		
		mioCB1.nome = "Loredana";
		mioCB1.cognome = "Bertè";
		mioCB1.intestatario();
		mioCB1.preleva = 500;
		mioCB1.prelievo();
		mioCB1.saldoAggiornato2();
		mioCB1.tassoInteresse = 10;
		mioCB1.interessi();
		mioCB1.saldo = 2000;
		mioCB1.saldoIniziale();
		mioCB1.versa = 2500;
		mioCB1.versamento();
		mioCB1.saldoAggiornato1();
	}

}
