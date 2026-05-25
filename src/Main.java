import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vidaBatman = 100;
        int vidaJoker = 100;

        System.out.print("Ataque de Batman: ");
        int ataqueBatman = sc.nextInt();
        vidaJoker -= ataqueBatman;

        System.out.print("Ataque de Joker: ");
        int ataqueJoker = sc.nextInt();
        vidaBatman -= ataqueJoker;

        System.out.println("Vida de Batman: " + vidaBatman);
        System.out.println("Vida de Joker: " + vidaJoker);

        sc.close(); 
    }
}