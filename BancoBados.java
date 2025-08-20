package banco;

import java.util.ArrayList;
import java.util.List;

public class BancoBados
{
    static List<Conta>  contas = new ArrayList<>();

    //TODO : criar função para cadastrar usuário em um arquivo, lançar exceção se usuário já cadastrado

    //TODO : criar função para buscar usuário em um arquivo, lançar exceção se usuário não for encontrado

    public  void adicionarConta(Conta conta){
        //TODO : verificar se existe arquivo, se sim lançar exceção de conta cadastrada para o usuario, se bão criar o arquivo
        contas.add(conta);
        System.out.println("Conta adiciona com sucesso " + conta);
    }

    /*TODO 1° Buscar pelo CPF, se não lançar exceção de conta não encontrada
    * */
    public  Conta buscarConta(int numero){
        for(Conta conta : contas){
            if(conta.getNumero() == numero){
                return conta;
            }
        }
        return null;
    }

    //TODO : criar função de cadastrar transações
    //
    // TODO : criar função de que lista as transações
}
