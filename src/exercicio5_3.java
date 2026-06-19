import java.util.Scanner;

public class exercicio5_3 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("Olá, seja bem-vindo(a).\nDigite um nome");
        String nome = scanner.nextLine();
        char [] vetor = new char[nome.length()];

        for(int i = 0; i < nome.length(); i++){
            vetor[i] =nome.charAt(i);
        }

        exibeVetor(vetor);


        scanner.close();

    }

    public static void exibeVetor(char[] vetor){
        System.out.println("\nAqui está o nome digitado mas invertido");
        for(int i = vetor.length; i > 0 ; i--){
            System.out.println(vetor[i-1]);
        }


    }

}
