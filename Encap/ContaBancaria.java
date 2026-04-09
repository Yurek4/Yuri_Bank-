package Encap;

public class ContaBancaria {
	private String titular;
	private double saldo;
	
	public String getTitular() {
		return titular;
	
	}
	public void  setTitular(String novoNome) {	
		titular = novoNome;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double novoSaldo) {
		saldo = novoSaldo;
	}
	public void deposito(double valor) {
		if(valor > 0) {
			saldo = saldo + valor;
		}else {
			System.out.println("Você não pode depositar um valor igual ou menos que zero");
		}
	}
	public void sacar(double valor) {
		if(saldo>=valor) {
			saldo = saldo - valor;			
		}else {
			System.out.println("Saldo insuficiente para o saque");
		}
		
	}
	
}

