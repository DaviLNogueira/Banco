package banco;

import banco.exception.DepositoException;
import banco.exception.NomeInvalido;
import banco.exception.SacarException;

public class ContaCorrente extends Conta implements RegistravelEmArquivo {

    private double limiteEmUso = 800;

    private double limiteAprovado = 800;

    public double getLimiteAprovado() {
        return limiteAprovado;
    }

    public double getLimiteEmUso() {
        return limiteEmUso;
    }

    public void setLimiteEmUso(double limiteEmUso) {
        this.limiteEmUso = limiteEmUso;
    }


    public ContaCorrente(Usuario usuario)  throws NomeInvalido {
        super(usuario);
    }

    public void depositar(double valor) throws DepositoException {
        if(valor <= 0){
            throw new DepositoException("Valor do saque deve ser maior que que R$ 0,00");
        }
        //restaurar valor do cheque especial
        if(this.getSaldo()  < 0){
            limiteEmUso += valor;
            if(limiteEmUso > limiteAprovado){
                limiteEmUso = limiteAprovado;
            }
        }
        this.addSaldo(valor);
    }

    @Override
    public void sacar(double valor) throws SacarException {
        if(valor > getSaldo() + getLimiteEmUso()){
            throw new SacarException("Saldo insuficiente para o saque");
        }
        if(valor > this.getSaldo()){
            this.setLimiteEmUso(this.getLimiteEmUso() - (valor - this.getSaldo()));
        }
        this.removeSaldo(valor);
    }

    @Override
    public void extrato() {
        super.extrato();
        System.out.printf("Limite disponivel: R$ %.2f\n", this.getLimiteEmUso());
        System.out.printf("Limite aprovado: R$ %.2f\n", this.getLimiteAprovado());
    }

    @Override
    public String gerarLinhaRegistro() {
        return getNumero() + "," + getSaldo() + "," +getLimiteEmUso() + "," + getLimiteAprovado() ;
    }
}
