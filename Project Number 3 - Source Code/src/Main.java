
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Data data = null;

        do {

            System.out.println();
            System.out.println("1 - Definir uma data.");
            System.out.println("2 - Definir a data actual do sistema.");
            System.out.println("3 - Verificar o número de dias decorridos desde a data de referência (01/01/1900)");
            System.out.println("4 - Verificar se o ano introduzido é um ano bissexto.");
            System.out.println("5 - Sair do programa.");

            System.out.print("Escolha uma opção:");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();


            switch (choice) {

                case 1:
                    System.out.println("Introduza uma data.");
                    System.out.print("Dia:");
                    Scanner inputDia = new Scanner(System.in);
                    int dia = inputDia.nextInt();

                    System.out.println();
                    System.out.print("Mês:");
                    Scanner inputMes = new Scanner(System.in);
                    int mes = inputMes.nextInt();

                    System.out.println();
                    System.out.print("Ano:");
                    Scanner inputAno = new Scanner(System.in);
                    int ano = inputAno.nextInt();

                    data = new Data(dia, mes, ano);

                    break;

                case 2:
                    new Data().setDataAtual();

                    break;

                case 3:

                    int dias = data.diasDecorridosDesdeReferencia();
                    System.out.println("Os números de dias decorridos desde 1 de Março de 1990: " + dias);

                    break;

                case 4:

                    if(data == null){
                        System.out.println("Precisa de inserir uma data primeiro.");
                    }
                    else {
                        boolean resposta = data.isAnoBissexto();

                        if(resposta){
                            System.out.println("A data que inseriu é ano bissexto");
                        }
                        else{
                            System.out.println("A data que inseriu não é ano bissexto.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Saiu do programa.");
                    System.exit(0);
                    break;

            }

        } while(true);
    }
}