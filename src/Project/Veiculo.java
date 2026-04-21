package Project;

public class Veiculo {

    public  String marca;
    public  String modelo;
    public  int ano;
    public  double precoDiaria;
    public  boolean disponivel = true;

    public String exibirDetalhes(){

        return "Marca: " + marca + "| Modelo: " +  modelo  + "| Ano do veiculo: " + ano + "| Preco da diaria: " + precoDiaria ;
    }

    public String alugar(){

        if(disponivel == true){
            disponivel = false;
            return "Você alugou";
        }else{
            return "Você já alugou esse veiculo";
        }

    }
    public void devolver(){
        if(disponivel == false){
            disponivel = true;
        }
    }

}
