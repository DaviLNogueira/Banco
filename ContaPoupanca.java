package banco;

import banco.exception.DepositoException;
import banco.exception.NomeInvalido;
import banco.exception.SacarException;


public class ContaPoupanca extends Conta {
    public ContaPoupanca(Usuario usuario) throws NomeInvalido {
        super(usuario);
    }

    public void depositar(double valor) throws DepositoException {
        if (valor <= 0) {
            throw new DepositoException("Valor do depósito deve ser maior que R$ 0,00");
        }
        this.addSaldo(valor);
    }

    @Override
    public void sacar(double valor) throws SacarException {
        if (valor <= 0) {
            throw new SacarException("Valor do saque deve ser maior que que R$ 0,00");
        }
        if (valor > this.getSaldo()) {
            throw new SacarException("Saldo insuficiente para o saque");
        }
        this.removeSaldo(valor);
    }


    @Override
    public String gerarLinhaRegistro() {
        return String.format("%s,%s", getNumero(), getSaldo());
    }
}
