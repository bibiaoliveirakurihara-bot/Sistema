import java.util.Scanner;

public class gs1 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String status;
        double co2PorDia=0, hidrogenioPorDia=0,combustivelPorFoguete=0,producaoTotal = 0,demandaTotal =0;
        int foguetes=0,dias=0,contador = 0;

        System.out.print("Quantidade de CO₂ disponível por dia:  ");
        co2PorDia = entrada.nextDouble();
        System.out.print("Quantidade de hidrogênio disponível por dia:  ");
        hidrogenioPorDia = entrada.nextDouble();
        System.out.print("Quantidade de foguetes da missão:  ");
        foguetes = entrada.nextInt();
        System.out.print("Quantidade de combustível necessária por foguete:  ");
        combustivelPorFoguete = entrada.nextDouble();
        System.out.print("Quantidade de dias de produção:  ");
        dias = entrada.nextInt();

        double[] producaoDiaria = new double[dias];
        // simula os dias de produção
        while (contador < dias) {
            if (hidrogenioPorDia >= co2PorDia) {
                producaoDiaria[contador] = co2PorDia;
            } else {
                producaoDiaria[contador] = 0;
            }
            contador++;
        }

        //soma a produção armazenada no vetor
        for (int i = 0; i < dias; i++) {
            producaoTotal += producaoDiaria[i];
        }
        demandaTotal = foguetes * combustivelPorFoguete;

        // status da missão
        if (producaoTotal >= demandaTotal) {
            status = "Combustível suficiente para a missão";
        } else if (producaoTotal >= demandaTotal * 0.5) {
            status = "Combustível parcialmente suficiente";
        } else {
            status = "Combustível insuficiente para a missão";
        }

        System.out.println("=== RELATÓRIO DE COMBUSTÍVEL ===");
        System.out.println("Combustível produzido: "+producaoTotal+ "kg");
        System.out.println("Demanda total da missão: "+ demandaTotal+ "kg");
        System.out.println("Dias simulados: " + dias +" dias");
        System.out.println("Status da missão :"+ status);

    }//main
}//class


