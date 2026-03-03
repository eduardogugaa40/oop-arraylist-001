import java.util.Scanner;
import java.util.ArrayList;


public class Main {
    static Scanner ler = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        boolean isRunning = true;
        //pessoas.add(new Pessoa("Eduardo", 19));

        while (isRunning) {
            int escolha;
            System.out.println("____");
            System.out.println("MENU");
            System.out.println("____");
            System.out.println("1 - Adicionar Pessoa");
            System.out.println("2 - Ver Pessoas");
            System.out.println("3 - Alterar Pessoa");
            System.out.println("4 - Remover Pessoa");
            System.out.println("5 - Sair");
            escolha = ler.nextInt();

            switch (escolha) {
                case 1:
                    adicionarPessoa(pessoas);
                    break;
                case 2:
                    verPessoa(pessoas);
                    break;
                case 3:
                    alterarPessoa(pessoas);
                    break;
                case 4:
                    removerPessoa(pessoas);
                    break;
                case 5:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Opcão invalida!");
                    break;
            }
        }

    }

    //METDODO ADICIONAR PESSOA:
    public static void adicionarPessoa(ArrayList<Pessoa> pessoas) {
        String nomeForConstructor;
        int idadeForConstructor;
        System.out.print("Nome: ");
        nomeForConstructor = ler.next();
        System.out.print("Idade: ");
        idadeForConstructor = ler.nextInt();

        pessoas.add(new Pessoa(nomeForConstructor, idadeForConstructor));
        System.out.println("Pessoa adicionada com sucesso!!");
    }

    //METODOS DE VIZUALIZACAO
    public static void verPessoa(ArrayList<Pessoa> pessoas) {
        System.out.println("1 - Ver todos");
        System.out.println("2 - Ver uma pessoa");
        int esc = ler.nextInt();
        if (esc == 1) {
            for (Pessoa pessoa : pessoas) {
                System.out.println("Nome: " + pessoa.getNome());
                System.out.println("Idade: " + pessoa.getIdade());
                System.out.println("---------------------");
            }
        }else if (esc == 2){
            System.out.print("Ver pessoa do indice: ");
            int indice = ler.nextInt();

            System.out.println("Nome: " + pessoas.get(indice).getNome());
            System.out.println("Idade: " + pessoas.get(indice).getIdade());
        }
    }

    //METODOS DE ALTERAÇÃO
    public static void alterarPessoa(ArrayList<Pessoa> pessoas) {

        System.out.print("Escolha o indice da pessoa a alterar: ");
        int indice = ler.nextInt();
        System.out.println("1 - alterar nome");
        System.out.println("2 - alterar idade");
        System.out.println("3 - alterar os dois");
        int esc = ler.nextInt();
        switch (esc) {
            case 1:
                changeNome(pessoas.get(indice));
                break;
            case 2:
                changeIdade(pessoas.get(indice));
                break;
            case 3:
                changeNome(pessoas.get(indice));
                changeIdade(pessoas.get(indice));
                break;
            default:
                System.out.println("Opcao invalida!!");
                break;
        }
    }

    public static void changeNome(Pessoa pessoa) {
        System.out.println("Escreva o novo nome: ");
        pessoa.setNome(ler.next());
        System.out.println("Nome alterado com sucesso!");
    }

    public static void changeIdade(Pessoa pessoa) {
        System.out.println("Escreva a nova idade");
        pessoa.setIdade(ler.nextInt());
        System.out.println("Idade alterada com sucesso!");
    }

    //METODO DE REMOÇÃO

    public static void removerPessoa (ArrayList<Pessoa> pessoas) {
        System.out.print("Indice da pessoa a ser removida: ");
        int indice = ler.nextInt();

        pessoas.remove(indice);
        System.out.println("Pessoa removida com sucesso!");
    }
}