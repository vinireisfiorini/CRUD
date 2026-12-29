package gestaoCRUD.Poo;

public abstract class Veliculo {
// ATRIBUTOS

    private String modelo;
    private String placa;
    private String marca;

// CONSTRUTOR
    public Veliculo(String modelo, String placa, String marca) {
        this.modelo = modelo;
        this.placa = placa;
        this.marca = marca;
    }

// METODO ABSTRATO
    public abstract void calularIpva();

// GETTERS SETTERS
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

// METODOS
    public void listaStatus(){

    }
}
