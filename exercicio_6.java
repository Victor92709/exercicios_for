import java.util.Scanner;

public class exercicio_6 {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        
        int qtdcad1 = 0;
        int qtdcad2 = 0;
        int qtdcad3 = 0;
        int qtdcad4 = 0;
        int qtdnulo = 0;
        int qtdbrc = 0;

    
        for (int cont = 0; cont<10; cont++){
            System.out.println("digite o numero do seu canditado ou digite 5 para Voto nulo ou 6 para Voto em branco");
            int voto = num.nextInt();
            if (voto >=7){
                System.out.println("numero invalido, digite de 1 a 4 para escolher o seu canditado, digite 5 para Voto nulo ou 6 para Voto em branco");
            voto = num.nextInt();
            if (voto == 1){
                qtdcad1++;
            }
            else if (voto == 2){
                qtdcad2++;
            }
            else if (voto == 3){
                qtdcad3++;
            }
            else if (voto == 4){
                qtdcad4++;
            }
            else if (voto == 5){
                qtdnulo++;
            }
            else if (voto == 6){
                qtdbrc++;
            }
            }
                
            else if (voto == 1){
                qtdcad1++;
            }
            else if (voto == 2){
                qtdcad2++;
            }
            else if (voto == 3){
                qtdcad3++;
            }
            else if (voto == 4){
                qtdcad4++;
            }
            else if (voto == 5){
                qtdnulo++;
            }
            else if (voto == 6){
                qtdbrc++;
            }
            

        }
        System.out.println("O candidato 1 tem: "+ qtdcad1 + " votos" );
        System.out.println("O candidato 2 tem: "+ qtdcad2 + " votos" );
        System.out.println("O candidato 3 tem: "+ qtdcad3 + " votos" );
        System.out.println("O candidato 4 tem: "+ qtdcad4 + " votos" );
        System.out.println("Tem: "+ qtdnulo + " votos nulos" );
        System.out.println("Tem: "+ qtdbrc + " votos em branco"  );
        num.close();
    }
    
}
