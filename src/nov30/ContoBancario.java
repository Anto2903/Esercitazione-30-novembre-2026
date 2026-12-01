package nov30;

public class ContoBancario {
	public String nome, cognome;
	public double saldo;
	public double versa, preleva;
	public int tassoInteresse;
	
	public void intestatario() {
		System.out.println("Estratto conto di " + nome + " " + cognome);
		System.out.println("================================");
	}
	
	public void saldoIniziale() {
		System.out.println("Il tuo saldo iniziale è di " + saldo + " euro");		
	}
	
	public void versamento() {
		System.out.println("Hai versato " + versa + " euro");
	}
	
	public void saldoAggiornato1() {
		saldo = versa + saldo;
		System.out.println("Saldo aggiornato: " + saldo + " euro");
	}
	
	public void prelievo () {
		System.out.println("Hai prelevato " + preleva + " euro");
	}
	
	public void saldoAggiornato2() {
		saldo = saldo - preleva;
		System.out.println("Saldo aggiornato: " + saldo + " euro");
	}
	
	public void interessi () {
		saldo = (saldo * tassoInteresse) / 100.0 + saldo;
		System.out.println("Il tuo saldo con interessi è di " + saldo + " euro");
	}
	
}
