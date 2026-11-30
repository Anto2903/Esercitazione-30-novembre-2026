package nov30;

public class ContoBancario {
	public String nome, cognome;
	public double saldoIniziale;
	public double saldoAggiornato;
	public double importo;
	public double versa, preleva;
	public double percentuale;
	
	public void intestatario() {
		System.out.println("Estratto conto di " + nome + " " + cognome);
		System.out.println("================================");
	}
	
	public void saldoIniziale() {
		System.out.println("Il tuo saldo iniziale è di " + saldoIniziale + " euro");		
	}
	
	public void versamento() {
		System.out.println("Hai versato " + versa + " euro");
	}
	
	public void saldoAggiornato1() {
		saldoAggiornato = versa + saldoIniziale;
		System.out.println("Saldo aggiornato: " + saldoAggiornato + " euro");
	}
	
	public void prelievo () {
		System.out.println("Hai prelevato " + preleva + " euro");
	}
	
	public void saldoAggiornato2() {
		importo = saldoAggiornato - preleva;
		System.out.println("Saldo aggiornato: " + importo + " euro");
	}
	
	public void interessi () {
		percentuale = saldoAggiornato * (3.0/100.0);
		System.out.println("Saldo con interesse del 3%: " + percentuale + " euro");
	}
	
}
