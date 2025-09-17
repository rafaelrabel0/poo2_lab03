package ex_04;

import java.util.Arrays;

public class Empresa {

    private String nome;
    private String[] funcionarios;

    public Empresa() {
        this.nome = "Empresa Desconhecida";
        this.funcionarios = new String[8]; // Posições iniciam como null
    }

    public Empresa(String nome, String[] funcionarios) {
        this.nome = nome;
        this.funcionarios = funcionarios;
    }

    public void imprimirFuncionarios() {
        System.out.println("Nome da Empresa: " + this.nome);
        System.out.println("Funcionários: " + Arrays.toString(this.funcionarios));
    }

    public int contarFuncionarios() {
        int contador = 0;
        for (String funcionario : this.funcionarios) {
            if (funcionario != null) {
                contador++;
            }
        }
        return contador;
    }

    public boolean verificarFuncionario(String nomeFuncionario) {
        for (String funcionario : this.funcionarios) {
            if (funcionario != null && funcionario.equals(nomeFuncionario)) {
                return true;
            }
        }
        return false;
    }
}