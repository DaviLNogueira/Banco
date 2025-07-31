package banco;

import java.util.ArrayList;
import java.util.List;

public class BancoBados
{
    static List<Conta>  contas = new ArrayList<>();

    public  void adicionarConta(Conta conta){
        contas.add(conta);
        System.out.println("Conta adiciona com sucesso " + conta);
    }
    public  Conta buscarConta(int numero){
        for(Conta conta : contas){
            if(conta.getNumero() == numero){
                return conta;
            }
        }
        return null;
    }
}
