public class Vetor {
    private Aluno[] alunos;
    private int tamanho;
    public Vetor() {
        alunos = new Aluno[10];
        tamanho = 0;
    }
    private void aumentarCapacidade() {
        Aluno[] novoArray = new Aluno[alunos.length * 2];
        for (int i = 0; i < alunos.length; i++) {
            novoArray[i] = alunos[i];
        }
        alunos = novoArray;
    }
    public void inserir(Aluno aluno) {
        if (tamanho == alunos.length) {
            aumentarCapacidade();
        }
        alunos[tamanho] = aluno;
        tamanho++;
    }
    public void listarTodos() {
        if (tamanho == 0) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            for (int i = 0; i < tamanho; i++) {
                System.out.println(alunos[i]);
            }
        }
    }
    public void exibirMaiorNota() {
        if (tamanho == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        Aluno maior = alunos[0];
        for (int i = 1; i < tamanho; i++) {
            if (alunos[i].getNota() > maior.getNota()) {
                maior = alunos[i];
            }
        }
        System.out.println("Maior nota: " + maior);
    }
    public void exibirMenorNota() {
        if (tamanho == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        Aluno menor = alunos[0];
        for (int i = 1; i < tamanho; i++) {
            if (alunos[i].getNota() < menor.getNota()) {
                menor = alunos[i];
            }
        }
        System.out.println("Menor nota: " + menor);
    }
    public void calcularMedia() {
        if (tamanho == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        double soma = 0;
        for (int i = 0; i < tamanho; i++) {
            soma += alunos[i].getNota();
        }
        double media = soma / tamanho;
        System.out.println("Média da turma: " + media);
    }
    public boolean pesquisarPorNome(String nome) {
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }
    public void excluirPorNome(String nome) {
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nome)) {
                for (int j = i; j < tamanho - 1; j++) {
                    alunos[j] = alunos[j + 1];
                }
                alunos[tamanho - 1] = null;
                tamanho--;
                System.out.println("Aluno removido com sucesso!");
                return;
            }
        }
        System.out.println("Aluno não encontrado.");
    }
    public int quantidadeAlunos() {
        return tamanho;
    }
}
