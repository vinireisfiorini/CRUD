package alunoCRUD;

import java.util.ArrayList;
import java.util.List;

public class AlunoRepoitory {

    // Lista responsável por armazenar todos os alunos cadastrados.
    private List<Alunos> listarAluno = new ArrayList<>();

    /**
     * Retorna a lista de alunos cadastrados.
     */
    public List<Alunos> listarAluno() {
        return listarAluno;
    }

    /**
     * CREATE: adiciona um novo aluno à lista.
     *
     * @param aluno objeto Alunos que será armazenado.
     */
    public void salvarAluno(Alunos aluno) {
        listarAluno.add(aluno);
        System.out.println("Aluno salvo com sucesso!");
    }

    /**
     * READ: busca e retorna somente os alunos aprovados.
     * Um aluno é considerado aprovado quando sua nota é maior ou igual a 7.0.
     *
     * @return lista contendo os alunos aprovados.
     */
    public List<Alunos> listarAprovados() {
        List<Alunos> aprovados = new ArrayList<>();

        for (Alunos aluno : listarAluno) {
            if (aluno.getNotaFinal() >= 7.0) {
                aprovados.add(aluno);
                System.out.println("Aluno aprovado listado!");
            }
        }

        return aprovados;
    }

    /**
     * READ: procura um aluno utilizando sua matrícula.
     *
     * @param matricula número de matrícula utilizado na busca.
     * @return aluno encontrado ou null caso não exista.
     */
    public Alunos buscarPorMatricula(int matricula) {

        for (Alunos aluno : listarAluno) {
            if (aluno.getMatricula() == matricula) {
                return aluno;
            }
        }

        return null;
    }

    /**
     * READ: procura todos os alunos matriculados em determinado curso.
     *
     * @param curso nome do curso utilizado na busca.
     * @return lista com os alunos encontrados.
     */
    public List<Alunos> buscarPorCurso(String curso) {
        List<Alunos> buscar = new ArrayList<>();

        for (Alunos aluno : listarAluno) {
            if (aluno.getCurso().equals(curso)) {
                buscar.add(aluno);
            }
        }

        return buscar;
    }

    /**
     * UPDATE: atualiza os dados de um aluno utilizando sua matrícula.
     *
     * @param matricula matrícula do aluno que será atualizado.
     * @param novoNome novo nome do aluno.
     * @param novoCurso novo curso do aluno.
     * @param novaNota nova nota final do aluno.
     * @return true se o aluno foi encontrado e atualizado;
     *         false se a matrícula não foi encontrada.
     */
    public boolean atualizar(
            int matricula,
            String novoNome,
            String novoCurso,
            double novaNota) {

        for (Alunos aluno : listarAluno) {
            if (aluno.getMatricula() == matricula) {

                aluno.setNome(novoNome);
                aluno.setCurso(novoCurso);
                aluno.setNotaFinal(novaNota);

                return true;
            }
        }

        return false;
    }

    /**
     * DELETE: remove um aluno utilizando sua matrícula.
     *
     * @param matricula matrícula do aluno que será removido.
     * @return true se a remoção aconteceu;
     *         false se o aluno não foi encontrado.
     */
    public boolean remover(int matricula) {

        Alunos aluno = buscarPorMatricula(matricula);

        if (aluno != null) {
            listarAluno.remove(aluno);
            return true;
        }

        return false;
    }
}