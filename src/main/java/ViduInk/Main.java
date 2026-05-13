package ViduInk;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        /*
        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }
        */

        /*
        Para fazer:
        Sistema para cadastro de produtos

        o	Crie um projeto chamado projeto-cadastro-produtos
        o	Este projeto deverá permitir ao usuário preencher o nome, preço, quantidade e data de validade de um produto.
        o	Ao final o sistema deverá gravar os dados do produto em um arquivo contendo as informações:
        	Id do produto (identificador único)
        	Nome
        	Preço
        	Quantidade
        	Total (preço * quantidade)
        	Data de validade
        	Vencido (Sim ou Não)
        •	Se a data de validade for menor que a data atual então o produto está vencido.

         */


        //Sistema de cadastro de produtos:

        //Criando um objeto para usar a Classe Scanner do Java:
        var scanner = new Scanner(System.in);

        var formatter = DateTimeFormatter.ofPattern("d/MM/yy");


        //Criando objeto para acessar o conteúdo da Classe produto:
        var produto = new Produto();

        //Criando soma dos produtos:
        var total = ("preço * quantidade");



        System.out.print("Bem vindo ao sistema de cadastro de produtos!");
        System.out.println("\nPor favor, insira os dados abaixo:");

        System.out.print("\nNome: ");
        produto.nome = scanner.nextLine();

        System.out.print("\nPreço: ");
        produto.preço = Double.parseDouble (scanner.nextLine());

        System.out.print("\nQuantidade: ");
        produto.quantidade = Integer.parseInt(scanner.nextLine());

        System.out.println("\nData de Validade: ");
        produto.validade = LocalDate.parse(scanner.nextLine(), formatter);

        //Preenchendo os dados do produto que são de responsabilidade do sistema

        produto.id = UUID.randomUUID(); //Gerando ID do produto
        produto.total = produto.preço * produto.quantidade; //Calculando o total
        produto.dataHoraCadastro = LocalDateTime.now(); //Gerando a data e hora atuais

        //Verificar se o produto está vencido:
        var dataAtual = LocalDate.now();

        // if validade < LocalDateTime.now() = ;
        if (dataAtual.isAfter(produto.validade)) {
            produto.vencido = true;
        }
        else {
            produto.vencido = false;
        }

        //Executar o método para salvar os dados do cliente
        produto.salvarDados();

        //Fim do sistema.

    }
}
