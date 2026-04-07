    import java.util.Scanner;
public class exercicio_3 {
    public static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        int numero;
        System.out.println("digite um numero de 1 a 9");
        numero = tec.nextInt();

        for(int cont = 1; cont<= numero; cont++){
            System.out.print(cont + ", ");
        }
        tec.close();
    }

}
