public class Aluno {
    // Atributos
    String nome;
    int matricula;
    double notaAv1;
    double notaAv2;

    // Construtor
    public Aluno(String nome, int matricula, double notaAv1, double notaAv2) {
        this.nome = nome;
        this.matricula = matricula;
        this.notaAv1 = notaAv1;
        this.notaAv2 = notaAv2;
    }

    // Métodos getters e setters (apenas onde for útil)
    public void setNotaAv1(double notaAv1) {
        this.notaAv1 = notaAv1;
    }

    public void setNotaAv2(double notaAv2) {
        this.notaAv2 = notaAv2;
    }

    // Mostrar dados do aluno
    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota AV1: " + notaAv1);
        System.out.println("Nota AV2: " + notaAv2);
        System.out.println("Média: " + calcularMedia());
        System.out.println("--------------------------");
    }

    // Calcular média
    public double calcularMedia() {
        return (notaAv1 + notaAv2) / 2.0;
    }

    // Verificar aprovação (regra: média >= 7.0 aprova, senão reprova)
    public void verificarAprovacao() {
        double media = calcularMedia();
        if (media >= 7.0) {
            System.out.println(nome + " está APROVADO com média " + media);
        } else {
            System.out.println(nome + " está REPROVADO com média " + media);
        }
    }
}
