package ex_02;

import java.util.Arrays;

public class Turma {
    private String nomeTurma;
    private String[] alunos;

    public Turma() {
        this.nomeTurma = "Sem Nome";
        this.alunos = new String[5]; // Posições são inicializadas como null
    }

    public Turma(String nomeTurma, String[] alunos) {
        this.nomeTurma = nomeTurma;
        this.alunos = alunos;
    }

    public void imprimirTurma() {
        System.out.println("Nome da Turma: " + this.nomeTurma);
        System.out.println("Alunos: " + Arrays.toString(this.alunos));
    }

    public int quantidadeAlunos() {
        int contador = 0;
        for (String aluno : this.alunos) {
            if (aluno != null) {
                contador++;
            }
        }
        return contador;
    }

    public boolean buscarAluno(String nomeBusca) {
        for (String aluno : this.alunos) {
            // Verifica se a posição não é nula e se o nome é igual ao buscado
            if (aluno != null && aluno.equals(nomeBusca)) {
                return true; // Encontrou, retorna true
            }
        }
        return false;
    }
}