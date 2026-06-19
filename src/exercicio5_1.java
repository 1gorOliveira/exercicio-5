import java.util.Scanner;

public class exercicio5_1 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("Olá, seja bem-vindo(a).\nDigite o tamanho do vetor que deseja completar");
        int tamanhoVetor = scanner.nextInt();
        int[] vetor = new int[tamanhoVetor];

        for(int i = 0; i < tamanhoVetor; i++){
            System.out.println("\nDigite o valor da casa ["+i+"] do vetor");
            vetor[i] = scanner.nextInt();
        }

        //Bubble Sort
        for (int i = 0; i < vetor.length; i++){
            for (int j = 0; j < vetor.length; j++){
                if (vetor[j]>vetor[i]) {
                    int aux = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = aux;
                }
            }
        }

        exibeVetor(vetor);

        scanner.nextLine();
        System.out.println("\nAgora digite um nome");
        String nome = scanner.nextLine();
        String maiusculo = nome.toUpperCase(); //deixa tudo maiúsculo para facilitar comparação
        int vogais =0;

        for(int i = 0; i < maiusculo.length(); i++) {
            char letra = maiusculo.charAt(i);
            if(letra == 'A' ||letra == 'E' ||letra == 'I' ||letra == 'O' ||letra == 'U' ){
                vogais+=1;
            }
        }



        System.out.println("\nO numero de vogais do nome "+nome+" é "+vogais);



        scanner.close();

    }

    public static void exibeVetor(int[] vetor){
        System.out.println("\nAqui estão os valores digitados em ordem crescente");
        for(int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }


    }

}
