package banco;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao implements RegistravelEmArquivo {
    private double valor;
    private double saldo;
    private LocalDateTime data;
    private TipoTransacao tipo;

    Transacao(double valor,  TipoTransacao tipo , double saldo) {
        this.valor = valor;
        this.tipo = tipo;
        this.saldo = saldo;
        data  = LocalDateTime.now();
    }

//    @Override
//    public String toString() {
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy H:mm:ss");
//        return String.format("%-10s R$ %.2f   %s   R$ %.2f \n",
//                tipo.name(),
//                valor,
//                data.format(formatter),
//                saldo);
//    }

    @Override
    public String gerarLinhaRegistro() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy H:mm:ss");
        return String.format("%-10s | R$%.2f | %s | R$ %.2f \n",
                tipo.name(),
                valor,
                data.format(formatter),
                saldo);
    }
}
