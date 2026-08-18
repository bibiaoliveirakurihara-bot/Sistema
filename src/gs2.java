import java.util.Scanner;

public class gs2 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        String status;
        double hidrogenio=0,consumoTotal = 0,aguaProduzida=0,consAgua=0,coDois=0;
        int qtdDias=0,qtdEstufa=0,diasSimulados = 0;

        System.out.print("Quantidade de CO₂ coletado da atmosfera marciana:");
        coDois = entrada.nextDouble();
        while (coDois<0){
            System.out.println("Digite uma quantidade válida:");
            coDois= entrada.nextInt();
        }//while

        System.out.print("Quantidade de hidrogênio disponível:");
        hidrogenio = entrada.nextDouble();
        while (hidrogenio<=0){
            System.out.println("Digite uma quantidade válida:");
            hidrogenio= entrada.nextInt();
        }//while

        System.out.print("Quantidade de módulos da estufa:");
        qtdEstufa = entrada.nextInt();
        while (qtdEstufa<=0){
            System.out.println("Digite a quantidade de módulos válida:");
            qtdEstufa= entrada.nextInt();
        }//while

        System.out.print("Consumo diário de água por módulo da estufa:");
        consAgua = entrada.nextDouble();
        while (consAgua<0){
            System.out.println("Digite uma quantidade válida:");
            consAgua= entrada.nextInt();
        }//while

        System.out.print("Quantidade de dias de operação desejados:");
        qtdDias = entrada.nextInt();
        while (qtdDias<=0){
            System.out.println("Digite uma quantidade de dias válidos:");
            qtdDias= entrada.nextInt();
        }//while


        //Cálculo da água total produzida
        if (hidrogenio >= coDois * 4) {
            aguaProduzida = coDois * 2;
        } else {
            aguaProduzida = 0;
        }

        // Vetor para armazenar o consumo diário dos módulos
        double[] consumoPorModulo = new double[qtdEstufa];
        for (int i = 0; i < qtdEstufa; i++) {
            consumoPorModulo[i] = consAgua;
        }

        //While para simular os dias + consumo da estufa
        while (diasSimulados < qtdDias) {
            for (int i = 0; i < qtdEstufa; i++) {
                consumoTotal += consumoPorModulo[i];
            }
            diasSimulados++;
        }

        //Verificação do funcionamento da estufa
        if (aguaProduzida>=consumoTotal){
            status = "Produção suficiente para operação total da estufa";
        } else if (aguaProduzida>=consumoTotal*0.5) {
            status = "Produção parcial: operação limitada da estufa";
        }else {
            status = "Produção insuficiente para sustentar a estufa";
        }

        System.out.println("== RELATÓRIO MARCIANO ==");
        System.out.println("Água produzida: " + aguaProduzida + "  litros");
        System.out.println("Consumo total da estufa: " + consumoTotal + "  litros");
        System.out.println("Dias simulados: " + diasSimulados);
        System.out.println("Status da operação: " + status);

    }//main
}//class
