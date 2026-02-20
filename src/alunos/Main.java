package alunos;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("Ana", 8.5, 5));
        alunos.add(new Aluno("Bruno", 9.0, 3));
        alunos.add(new Aluno("Carlos", 7.5, 2));
        alunos.add(new Aluno("Amanda", 8.5, 5));

        Collections.sort(alunos);
        /*
        Quem decide a ordem não é o Collections.sort, é o compareTo.”
        O compareTo diz qual item vem antes, dentre 2 itens (o this e o outro).
        Se retornar:
            negativo → this vem antes
            zero → iguais (tanto faz)
            positivo → this vem depois

        O Java não sabe o que é “crescente” ou “decrescente”.
        Ele só obedece ao sinal retornado pelo compareTo.

        Se quisermos outra ordenação, a ordenação decrescente, o que mudamos?
        Basta trocar a posição dos parâmetros de entrada e isso inverte os resultados.

        Se this = 10 e outro = 5
        Crescente:
        Integer.compare(10, 5) → retorna positivo (o 10 vem depois do 5)

        Decrescente:
        Integer.compare(5, 10) → retorn negativo (o 10 vem antes do 5)
         */

        for (Aluno a : alunos) {
            System.out.println(a);
        }
    }
}