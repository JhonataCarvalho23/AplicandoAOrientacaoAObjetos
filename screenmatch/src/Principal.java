import br.com.jhonata.screenmatch.modelos.Filme;
import br.com.jhonata.screenmatch.modelos.Serie;
import br.com.jhonata.screenmatch.modelos.calculos.CalculadoraDeTempo;

public class Principal {

    public static void main(String[] args) {
        Filme theMatrix = new Filme();

        theMatrix.setNome("The Matrix");
        theMatrix.setAnoDeLancamento(1999);
        theMatrix.setDuracaoEmMinutos(135);
        theMatrix.setIncluidoNoPlano(true);

        theMatrix.exibeFichaTecnica();
        theMatrix.avalia(9);
        theMatrix.avalia(8);
        theMatrix.avalia(9);

        System.out.println("Média de avaliações do filme: " +theMatrix.pegaMedia());

        Serie lost = new Serie();

        lost.setNome("Lost");
        lost.setAnoDeLancamento(2000);
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        lost.exibeFichaTecnica();
        lost.setMinutosPorEpisodio(50);
        System.out.println("Tempo em minutos para maratonar Lost: " + lost.getDuracaoEmMinutos());

        Filme avatar = new Filme();

        avatar.setNome("Avatar");
        avatar.setAnoDeLancamento(2023);
        avatar.setDuracaoEmMinutos(200);
        avatar.setIncluidoNoPlano(true);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(theMatrix);
        calculadora.inclui(lost);
        calculadora.inclui(avatar);

        System.out.println("Tempo total: " + calculadora.getTempoTotal());
    }

}