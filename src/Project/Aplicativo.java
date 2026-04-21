package Project;

import java.util.Scanner;

public class Aplicativo {

    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Veiculo veiculo = new Veiculo();
        Veiculo vehicular2 = new Veiculo();
        Veiculo vehicular3 = new Veiculo();

        System.out.println("---------------Veiculo 1---------------------");

            System.out.println("digite a marca do carro ");
            veiculo.marca = input.nextLine();

            System.out.println("Digite o modelo do carro: ");
            veiculo.modelo = input.nextLine();

            System.out.println("digite o ano do carro");
            veiculo.ano =  input.nextInt();

            System.out.println("Digite o valor da diaria do carro: ");
            veiculo.precoDiaria = input.nextDouble();
        input.nextLine();

        System.out.println("---------------Veiculo 2---------------------");

            System.out.println("digite a marca do carro ");
        vehicular2.marca = input.nextLine();

            System.out.println("Digite o modelo do carro: ");
        vehicular2.modelo = input.nextLine();

            System.out.println("digite o ano do carro");
        vehicular2.ano =  input.nextInt();

            System.out.println("Digite o valor da diaria do carro: ");
        vehicular2.precoDiaria = input.nextDouble();
        input.nextLine();

        System.out.println("---------------Veiculo 3---------------------");

            System.out.println("digite a marca do carro ");
        vehicular3.marca = input.nextLine();

            System.out.println("Digite o modelo do carro: ");
        vehicular3.modelo = input.nextLine();

            System.out.println("digite o ano do carro");
        vehicular3.ano =  input.nextInt();

            System.out.println("Digite o valor da diaria do carro: ");
        vehicular3.precoDiaria = input.nextDouble();



        System.out.println(veiculo.exibirDetalhes());
        System.out.println(vehicular2.exibirDetalhes());
        System.out.println(vehicular3.exibirDetalhes());


        System.out.println("selecione algum dos carros (1,2,3) ou 0 pra sair");
        int carro = input.nextInt();

        while(carro != 0) {

            switch (carro) {
                case 1:
                    if (veiculo.disponivel == false) {
                        System.out.println("quer devolver (S ou N)? ");
                        String opcao = input.next();
                        if (opcao.equals("S")) {
                            veiculo.devolver();
                        }
                    }else{
                        System.out.println(veiculo.alugar());
                    }
                    break;
                case 2:
                    if (vehicular2.disponivel == false) {
                        System.out.println("quer devolver (S ou N)? ");
                        String opcao = input.next();
                        if (opcao.equals("S")) {
                            vehicular2.devolver();
                        }
                    }else {
                        System.out.println(vehicular2.alugar());
                    }
                    break;
                case 3:
                    if (vehicular3.disponivel == false) {
                        System.out.println("quer devolver (S ou N)? ");
                        String opcao = input.next();
                        if (opcao.equals("S")) {
                            veiculo.devolver();
                        }
                    }else{
                        System.out.println(vehicular3.alugar());
                    }
                    break;
                default:
                    System.out.println("Digite novamente");
            }

            if (veiculo.disponivel == false && vehicular2.disponivel == false && vehicular3.disponivel == false ) {
                System.out.println("Todos já estão alugados !");
                System.out.println("Digite qual dos tres quer devolver (1,2,3)");
                int resposta = input.nextInt();

                switch (resposta) {
                    case 1:
                        veiculo.devolver();
                        break;
                        case 2:
                            vehicular2.devolver();
                            break;
                            case 3:
                                vehicular3.devolver();
                                break;
                                default:
                                    System.out.println("Digite novamente");
                }
            }
            System.out.println(" ");
            System.out.println("selecione algum dos carros (1,2,3) ou 0 pra sair");
            carro = input.nextInt();
        }

    }

}
