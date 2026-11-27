import java.util.Scanner;

public class Biblioteca{
    public static void main(String [] args){

        int numEmprestimo = 0;
        while (true){
        System.out.println("Bem vindo ao sistema de empréstimo da biblioteca.");
        System.out.println();

        Scanner answer = new Scanner(System.in);
        System.out.println("Gostaria de pegar um livro emprestado? S/N");
        String resposta = answer.nextLine();

        if (numEmprestimo < 3)
        {
            if (resposta.equals("S"))
            {
                numEmprestimo++;
                System.out.println("Empréstimo realizado!");
            }

            else if (resposta.equals("N"))
            {
                System.out.println("Programa encerrado."); break;
            }

            else {System.out.println("Opção inválida.");}

        }
        else {System.out.println("Você já possui 3 empréstimos. Não é possível concluir."); break;}

}}}