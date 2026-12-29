
package alunoCRUD;

/**
 * Classe responsável por representar um aluno.
 *
 * Cada objeto Alunos possui nome, curso, matrícula e nota final.
 */
public class Alunos {

    // Atributos privados: protegidos pelo encapsulamento.
    private String nome;
    private String curso;
    private int matricula;
    private double notaFinal;

    /**
     * Construtor responsável por inicializar os atributos do aluno.
     *
     * @param nome nome do aluno.
     * @param curso curso em que está matriculado.
     * @param matricula número de matrícula.
     * @param notaFinal nota final do aluno.
     */
    public Alunos(String nome, String curso, int matricula, double notaFinal) {
        this.nome = nome;
        this.curso = curso;
        this.matricula = matricula;
        this.notaFinal = notaFinal;
    }

    // GETTERS: permitem consultar os valores dos atributos.

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    public int getMatricula() {
        return matricula;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    // SETTERS: permitem modificar os valores dos atributos.

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }
}
