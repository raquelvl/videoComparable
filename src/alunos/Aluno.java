package alunos;

import java.util.Objects;

public class Aluno implements Comparable<Aluno> {

    private String nome;
    private double mediaFinal;
    private int faltas;

    public Aluno(String nome, double mediaFinal, int faltas) {
        this.nome = nome;
        this.mediaFinal = mediaFinal;
        this.faltas = faltas;
    }

    public String getNome() {
        return nome;
    }

    public double getMediaFinal() {
        return mediaFinal;
    }

    public int getFaltas() {
        return faltas;
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Aluno aluno)) return false;

        return Double.compare(getMediaFinal(), aluno.getMediaFinal()) == 0 && getFaltas() == aluno.getFaltas() && Objects.equals(getNome(), aluno.getNome());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getNome());
        result = 31 * result + Double.hashCode(getMediaFinal());
        result = 31 * result + getFaltas();
        return result;
    }

    @Override
    public int compareTo(Aluno outro) {
        /*
        A regra de retorno do método compareTo(T o) da interface java.lang.Comparable
        baseia-se na comparação do objeto atual (this) com o objeto passado como
        parâmetro de entrada (outro). Ele retorna um número inteiro (int) com as
        seguintes regras:

        . Número Negativo (ex: -1): Retornado se o objeto atual (this), o que está rodando
         o método, for menor que o objeto passado (outro).
        . Zero (0): Retornado se o objeto atual (this) for igual ao objeto passado (outro).
        . Número Positivo (ex: 1): Retornado se o objeto atual (this) for maior que o
        objeto passado (outro).
         */

        //do menor número de faltas para o maior número de faltas (ordenação natural)
        //return Integer.compare(this.getFaltas(), outro.getFaltas());

        //da menor media final para a maior média final
        //return Double.compare(outro.getMediaFinal(), this.getMediaFinal());

        //da maior media final para a menor média final

        //pela ordenação alfabética do nome
        //return this.getNome().compareTo(outro.getNome());

        //maior média para menor média e se as médias forem iguais, pela ordem alfabetica do nome
        if(getMediaFinal() != outro.getMediaFinal()) {
            return Double.compare(outro.getMediaFinal(), this.getMediaFinal());
        }
        return this.getNome().compareTo(outro.getNome());
    }



    @Override
    public String toString() {
        return nome + " - Média: " + mediaFinal + " - Faltas: " + faltas;
    }
}