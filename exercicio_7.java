import java.util.Scanner;

public class exercicio_7 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int cont = 0;
        int idade;
        double altura;
        double peso;
        int qtdidosos = 0;
        double mediaalt = 0;
        double pesototal = 0;
        double alttotal = 0;
            
        for(cont = 0; cont<10; cont++){
            System.out.println("digite a sua idade");
            idade = teclado.nextInt();
            System.out.println("digite seu peso");
            peso = teclado.nextDouble();
            System.out.println("digite sua altura");
            altura = teclado.nextDouble();
            
        if(idade >=50){
            qtdidosos++;
        }
        else if (idade>10 && idade < 20){
            alttotal += altura;
            mediaalt ++;
        }
        else if (peso > 0 && peso <40){
            pesototal++;
        }
        }
        Double mediaalturas = alttotal/mediaalt;
        double porcpeso = (pesototal/10)*100;
        System.out.println("a quantidade de pessoas com mais de 50 anos é: "+ qtdidosos);
        System.out.println("a média da alturas das pessoas com idade entre 10 e 20 anos é: "+ mediaalturas);
        System.out.println("a porcentagem de pessoas com peso inferior a 40 quilos é: "+ porcpeso+"%");
        teclado.close();
    }
}
