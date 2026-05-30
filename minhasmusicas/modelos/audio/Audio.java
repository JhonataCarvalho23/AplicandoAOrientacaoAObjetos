package minhasmusicas.modelos.audio;

public class Audio {
	private String titulo;
	private int totalCurtidas;
	private int totalReproducoes;
	private double classificacao;
	
	public String getTitulo(){
		return titulo;
	}
	
	public void setTitulo(String titulo){
		this.titulo = titulo;
	}
	
	
	
	public int getTotalCutidas(){
		return totalCurtidas;
	}
	
	
	public int getTotalReproducoes(){
		return totalReproducoes;
	}
	
	
	public double getClassificacao(){
		return classificacao;
	}
	
	
	
	public void curtir(){
		this.totalCurtidas ++;
	}
	
	public void reproduzir(){
		this.totalReproducoes ++;
	}
	
	public void mostrarInfo(){
		System.out.println("Nome: " + getTitulo());
	}
	
}
