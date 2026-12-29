package gestaoCRUD.Poo;
import java.util.ArrayList;
import java.util.List;

public class FrotaRepository{
    List<Veliculo> velc = new ArrayList<Veliculo>();

    public void addVeliculo(Veliculo v){
        velc.add(v);
    }

    public Veliculo buscarPorPlaca(String p){
        for(Veliculo v : velc){
            if(p.equals(v.getPlaca())){
                return v;
            }
        }
        return null;
    }

    public List<Veliculo> listarPorTipo(){
        List<Veliculo> resultado = new ArrayList<>();

        for(Veliculo  v : velc){
            if(v.getModelo().equals("Moto")){
                resultado.add(v);
                System.out.println("Moto! +1");
            }else if(v.getModelo().equals("Carro")){
                resultado.add(v);
                System.out.println("Carro +1");
            }
        }
        return resultado;
    }

    public List<Veliculo> removerPorPlaca(String p){
        List<Veliculo> removerPP = new ArrayList<>();

        for(Veliculo v: velc){
            if(p.equals(v.getPlaca())){
                removerPP.add(v);
                System.out.println("Moto! -1");
            }
        }
        velc.removeAll(removerPP);
        return removerPP;
    }

    public void listaStatus(){
        int contador = 1;
        for(Veliculo v: velc){
            System.out.println(contador + " - " + v.getPlaca());
            contador++;
        }
    }



}
