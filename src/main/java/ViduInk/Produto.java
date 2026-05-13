package ViduInk;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

//Classe de modelo de dados para Produto
public class Produto {

    //Atributos do produto
    public UUID id;
    public String nome;
    public Double preço;
    public Integer quantidade;
    public LocalDate validade;
    public Double total;
    public Boolean vencido;
    public LocalDateTime dataHoraCadastro;


    //Método para salvar os dados do produto em um arquivo:
    public void salvarDados() {
        try {
            //Definir local e nome do arquivo
            var fileWriter = new FileWriter("c:\\Aula01\\produtos.txt", true);
            //Adicionar dados (escrever) no arquivo:
            var printWriter = new PrintWriter(fileWriter);

            printWriter.write("\nID DO PRODUTO....: " + id);
            printWriter.write("\nNOME.............: " + nome);
            printWriter.write("\nPREÇO............: " + preço);
            printWriter.write("\nQUANTIDADE.......: " + quantidade);
            printWriter.write("\nTOTAL............: " + total);
            printWriter.write("\nDATA DE VALIDADE.: " + validade);
            printWriter.write("\nVENCIDO..........: " + (vencido ? "SIM" : "NÃO"));
            printWriter.write("\n----------");

            printWriter.write("\ndataHoraCadastro");

            //Fechar o arquivo
            printWriter.close();

            System.out.println("Dados gravados com sucesso!");

        }
        catch (Exception e) {
            System.out.println("\nErro ao gravar dados!");
        }
    }
}
