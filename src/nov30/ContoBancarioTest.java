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
	}

}
