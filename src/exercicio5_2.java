import java.util.Scanner;

public class exercicio5_2 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);


        System.out.println("Olá, seja bem-vindo(a).\nDigite o tamanho do vetor que deseja completar");
        int tamanhoVetor = scanner.nextInt();
        int[] vetor = new int[tamanhoVetor];

        for(int i = 0; i < tamanhoVetor; i++){
            System.out.println("\nDigite o valor da casa ["+i+"] do vetor");
            vetor[i] = scanner.nextInt();
        }

        for (int i = 0; i < vetor.length; i++){
            if(vetor[i]%2 == 0){
                vetor[i] = vetor[i] * 2;
            }
            else {
                vetor[i] = (int) Math.pow(vetor[i], 2);
            }
        }

        exibeVetor(vetor);

        scanner.close();

    }

    public static void exibeVetor(int[] vetor){
        System.out.println("\nOs valores pares foram multiplicados por 2 e os valores ímpares foram elevados à 2");
        for(int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }


    }

}
