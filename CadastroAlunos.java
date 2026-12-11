import java.util.ArrayList;
import java.util.List;

/**
 * CadastroAlunos — cadastro de alunos com média e aprovação em Java.
 *
 * Guarda nome e nota de cada aluno, calcula a média da turma,
 * mostra quem foi aprovado (nota >= 6) e quem ficou de recuperação.
 */
public class CadastroAlunos {

    static class Aluno {
        String nome;
        double nota;

        Aluno(String nome, double nota) {
            this.nome = nome;
            this.nota = nota;
        }

        boolean aprovado() {
            return nota >= 6.0;
        }
    }

    static double mediaDaTurma(List<Aluno> alunos) {
        if (alunos.isEmpty()) {
            return 0;
        }
        double soma = 0;
        for (Aluno aluno : alunos) {
            soma += aluno.nota;
        }
        return soma / alunos.size();
    }

    public static void main(String[] args) {
        System.out.println("=== Cadastro de Alunos ===");
        List<Aluno> alunos = new ArrayList<>();
        alunos.add(new Aluno("Ana", 8.5));
        alunos.add(new Aluno("Bruno", 5.0));
        alunos.add(new Aluno("Carla", 9.0));
        alunos.add(new Aluno("Diego", 6.0));
        alunos.add(new Aluno("Elisa", 4.5));

        int aprovados = 0;
        for (Aluno aluno : alunos) {
            String situacao = aluno.aprovado() ? "APROVADO ✅" : "RECUPERAÇÃO ⚠️";
            if (aluno.aprovado()) {
                aprovados++;
            }
            System.out.printf("%-8s nota %.1f  %s%n", aluno.nome, aluno.nota, situacao);
        }

        double media = mediaDaTurma(alunos);
        System.out.printf("Média da turma: %.2f%n", media);
        System.out.printf("Aprovados: %d de %d%n", aprovados, alunos.size());

        boolean ok = alunos.size() == 5
                && aprovados == 3
                && Math.abs(media - 6.6) < 0.001;
        System.out.println(ok ? "Teste: OK ✅" : "Teste: FALHOU ❌");
        if (!ok) {
            System.exit(1);
        }
    }
}
