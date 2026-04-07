import java.util.Scanner;
public class exercicio_4 {
    public static void main(String[] args) {

        Scanner num = new Scanner(System.in);
        double somaalt = 0;
        double numerodeidosos = 0;
    


        for (int cont = 0; cont<10; cont++){
            System.out.println("digite a sua idade");
            double idade = num.nextInt();
            System.out.println("digite a sua altura");
            double altura = num.nextInt();
            if (idade> 50){
                somaalt += altura;
                numerodeidosos++;
        }
        }
        if (numerodeidosos> 0){
            System.out.println("a soma da idade dos idosos é " + (somaalt/numerodeidosos));
        }
        
        num.close();
    }

}

