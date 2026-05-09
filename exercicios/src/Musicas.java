public class Musicas {
    public static void main(String[] args) {
        ClasseMusicas musica1 = new ClasseMusicas();
        ClasseMusicas musica2 = new ClasseMusicas();

        musica1.avalia(7);
        musica1.avalia(6);
        musica1.avalia(5);

        musica1.mediaDasAvaliacoes();

        musica2.avalia(10);
        musica2.avalia(6);
        musica2.avalia(8);

        musica2.mediaDasAvaliacoes();

        musica1.nome = "Chuva De Novembro";
        musica1.artista = "Projota";
        musica1.anoDeLancamento = 2012;

        musica1.nome = "Nos Céu Dos Braços  Teus";
        musica1.artista = "Canção de Di Paullo & Paulino";
        musica1.anoDeLancamento = 2000;

        musica1.exibaFicha();
        musica2.exibaFicha();
    }
}
