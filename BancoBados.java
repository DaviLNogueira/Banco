package banco;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class BancoBados
{
    static List<Conta>  contas = new ArrayList<>();

    //TODO : criar função para cadastrar usuário em um arquivo, lançar exceção se usuário já cadastrado
    public void cadastrarUsuario(Usuario usuario) throws IOException {
        criarArquivo(usuario,"usuario_" + usuario.getCpf() );

    }

    public Usuario buscarUsuario(String cpf) throws IOException {
        return getUsario("usuario_" + cpf);
    }

    private void criarArquivo(Object object ,String caminhoArquivo) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(getPath(caminhoArquivo), StandardOpenOption.APPEND)){
            writer.write(object.toString());
            writer.newLine();
        }catch (IOException ioException){
            throw new RuntimeException(ioException.getMessage());
        }
    }

    private Path getPath(String caminhoFormatado) throws IOException {
        Path caminho = Paths.get("arquivos" , caminhoFormatado+".txt");
        if(!caminho.toFile().exists()){
            caminho.toFile().createNewFile();
        }
        return caminho;
    }

    public Usuario getUsario(String caminhoArquivo){
        Usuario usuario = null;
        try(BufferedReader reader = Files.newBufferedReader(getPath(caminhoArquivo))){
            String linha;

            while((linha= reader.readLine()) != null){
                usuario = converter(linha);
            }

        }catch (IOException ioException){
            throw new RuntimeException();
        }
        return usuario;
    }

    private Usuario converter(String linha) {
        var usuario = new Usuario();
        List<String> strings = Arrays.asList(linha.split(","));
        Iterator<String> iterator = strings.iterator();
        String cpf = iterator.next();
        String nome = iterator.next();
        usuario.setCpf(cpf);
        usuario.setNome(nome);
        return usuario;
    }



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
