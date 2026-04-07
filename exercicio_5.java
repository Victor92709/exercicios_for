import java.util.Scanner;

public class exercicio_5 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
 
        int reprovado = 0;
        int exame = 0;
        int aprovado = 0;
        double media = 0;
        double somadasmedias = 0;


        for (int cont = 0; cont<6; cont++){
            System.out.println("digite a sua primeira nota");
            double nota1 = teclado.nextDouble();
            System.out.println("digite a sua segunda nota");
            double nota2 = teclado.nextDouble();
            media = ((nota1+nota2)/2);
            if (media<=3){
                reprovado++;
            }
            else if (media<=7){
                exame++;
            }
            else if (media>=7){
                aprovado++;
            }
            somadasmedias += media/6;
        } 
    System.out.println(reprovado + " foram reprovados.");
    System.out.println(exame + " precisão fazer o exame.");
    System.out.println(aprovado + " estão aprovados.");
    System.out.println(somadasmedias + " essa é a media dos seus alunos.");
    teclado.close();  
    }

}
