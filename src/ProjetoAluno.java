// Arquivo: ProjetoAluno.java
public class ProjetoAluno {
    public static void main(String[] args) {
        // 1. Criando dois objetos da classe Aluno
        Aluno aluno1 = new Aluno("Pedro", 12345, 7.0, 8.5);
        Aluno aluno2 = new Aluno("Maria", 67890, 5.0, 4.0);

        // Mostrando dados iniciais
        System.out.println("=== Dados dos alunos ===");
        aluno1.mostrarDados();
        aluno2.mostrarDados();

        // 2. Atualizando a nota de um aluno
        aluno2.setNotaAv2(6.5);

        // 3. Mostrando dados atualizados
        System.out.println("\n=== Dados atualizados do aluno 2 ===");
        aluno2.mostrarDados();

        // 4 e 5. Verificando aprovação (usa calcularMedia dentro)
        System.out.println("\n=== Situação dos alunos ===");
        aluno1.verificarAprovacao();
        aluno2.verificarAprovacao();
    }
}
