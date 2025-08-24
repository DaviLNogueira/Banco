package banco;

import banco.exception.DepositoException;
import banco.exception.NomeInvalido;
import banco.exception.SacarException;

import java.util.ArrayList;
import java.util.List;

public abstract class Conta implements RegistravelEmArquivo {


    //TODO: 1° Substituir titular por uma classe que represente(Usuario) [ok]
    private Usuario usuario;
    private double saldo;
    private  int numero = 0;
    private static  int contador = 0;

    //TODO : 2° Substituir por um arquivo
    private  List<Transacao> movimentacoes;


    public Conta(Usuario usuario) throws NomeInvalido {
        this.usuario = usuario;
        this.saldo = 0;
        this.numero = ++contador ;
        this.movimentacoes = new ArrayList<>();
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public abstract void depositar(double valor)  throws DepositoException;

    public abstract void sacar(double valor) throws SacarException;

    //TODO : registar a transação no arquivo, caso não exista crie o arquivo
    private void registrarTransacao(double valor, TipoTransacao tipo){

        Transacao transacao = new Transacao(valor, tipo, this.getSaldo());
        movimentacoes.addFirst(transacao);
    }

     void addSaldo(double valor) {
        this.saldo += valor;
        registrarTransacao(valor, TipoTransacao.DEPOSITO);
    }

    void removeSaldo(double valor) {
        this.saldo -= valor;
        this.registrarTransacao(valor, TipoTransacao.SAQUE);
    }

    //TODO: chamar a função da BancodeDados, caso nãao exista apenas informar "Não há movimentações registradas"
    public void extrato(){
        System.out.println("═══════════════════ EXTRATO ═══════════════════");
        System.out.printf(this.toString());
        System.out.println("═════════════════════════════════════════════════");
        if (movimentacoes.isEmpty()) {
            System.out.println("Não há movimentações registradas");
            return;
        }
        for(Transacao transacao : movimentacoes){
            System.out.println(transacao);
        }
    }

    @Override
    public String toString() {
        return String.format("%s,%s", getNumero(), getSaldo());
    }
}
