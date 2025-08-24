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

    public void armazenaRegistro(RegistravelEmArquivo regs,Usuario usuario, String tipo) throws IOException {
        //criarArquivo(regs,"conta_" + usuario.getCpf());;
        criarArquivo(regs,tipo + usuario.getCpf());;
    }


    //Com os dados do object, escreve no arquivo(usuario,conta) informado no path em formato de String
    //private void criarArquivo(Object object ,String caminhoArquivo) throws IOException {
    private void criarArquivo(RegistravelEmArquivo regs ,String caminhoArquivo) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(getPath(caminhoArquivo), StandardOpenOption.APPEND)){
            writer.write(regs.gerarLinhaRegistro());
            writer.newLine();
        }catch (IOException ioException){
            throw new RuntimeException(ioException.getMessage());
        }
    }


    //verifica se o arquivo, informado na String, com dado CPF existe. Caso não, ele cria
    private Path getPath(String caminhoFormatado) throws IOException {
        Path caminho = Paths.get("arquivos" , caminhoFormatado+".txt");
        if(!caminho.toFile().exists()){
            caminho.toFile().createNewFile();
        }
        return caminho;
    }

    //cria o path do usuario + cpf
    public Usuario buscarUsuario(String cpf) throws IOException {
        return getUsario("usuario_" + cpf);
    }


    public Usuario getUsario(String caminhoArquivo){
        Usuario usuario = null;

        try(BufferedReader reader = Files.newBufferedReader(getPath(caminhoArquivo))){
            String linha;

            //Verifica se o arquivo está vazio
            if(!reader.ready()){
                throw new RuntimeException("Não é possível criar conta sem usuário cadastrado previamente!");
            }

            while((linha = reader.readLine()) != null){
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

    public  void adicionarConta(Conta conta){
        //TODO : verificar se existe arquivo, se sim lançar exceção de conta cadastrada para o usuario, se bão criar o arquivo


        contas.add(conta);
        System.out.println("\nConta adicionada com sucesso " + conta);
    }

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
