package minhasmusicas.modelos.main;

import minhasmusicas.modelos.audio.AudiosPreferidos;
import minhasmusicas.modelos.audio.Musica;
import minhasmusicas.modelos.audio.Podcast;

public class Main {

	public static void main(String[] args) {
		
		Musica yeshua = new Musica();
		
		yeshua.setTitulo("Yeshua");
		yeshua.setCantor("José Jr");
		yeshua.setGenero("Louvor");
		
		for (int i = 0; i < 1000; i++){
			yeshua.reproduzir();
		}
		for (int i = 0; i < 500; i++){
			yeshua.curtir();
		}

		Podcast PodPorco = new Podcast();
		
		PodPorco.setTitulo("PodPorco");
		PodPorco.setApresentador("Jhonata");

		for (int i = 0; i < 1500; i++){
			PodPorco.reproduzir();
		}
		for (int i = 0; i < 500; i++){
			PodPorco.curtir();
		}
		
		AudiosPreferidos preferidos = new AudiosPreferidos();
		
		yeshua.mostrarInfo();
		preferidos.inclui(yeshua);
		
		
		PodPorco.mostrarInfo();
		preferidos.inclui(PodPorco);
	}

}
