package gerenciadortarefas;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {

    List<Tarefa> gt = new ArrayList<>();

    public void addTarefa(Tarefa t){
        gt.add(t);
    }

    public List<Tarefa> listarPendentes(){
        List<Tarefa> list = new ArrayList<>();

        for(Tarefa t: gt){
            if(!t.getConcluida()){
                list.add(t);
                System.out.println("Tarefa adicionada! +1");
            }else{
                System.out.println("Nao foi possivel adicionar a tarefa!!");
            }
        }
        return list;
    }

    public void marcarConcluida(int id){
        for(Tarefa t: gt){
            if(t.getId() == (id)){
                t.setConcluida(true);
                System.out.println("Tarefa concluida!");
            }
            break;
        }
    }

    public List<Tarefa> limparTarefas(){
        List<Tarefa> limpar = new ArrayList<>();

        for(Tarefa t: gt){
            if(t.getConcluida()){
                limpar.add(t);
                System.out.println("Tarefas limpas!!");
            }
        }
        gt.removeAll(limpar);
        return limpar;
    }

}
