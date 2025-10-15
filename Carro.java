package projeto_LPA.aula12;

public class Carro {
	private String modelo;
	private Motor motor; // agregação

	public Carro(String modelo, Motor motor) {
		this.modelo = modelo;
		this.motor = motor;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String moelo) {
		this.modelo = modelo;
	}
}