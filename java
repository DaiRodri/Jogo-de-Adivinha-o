import java.util.Random;
import java.util.Scanner;

public class jogoadivinhacao {
    
    public static void main(String[] args){
        
        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random ();
        
        int numerosecreto = aleatorio.nextInt(100) +1;
        
        int tentativasmaximas = 7;
        int tentativas = 0;
        boolean acertou = false;
        
        System.out.println(" Bem vindo ao jogo de adivinhação");
        System.out.println("Tente advinhar o número entre 1 e 100");
        System.out.println("Você tem " +  tentativasmaximas  +  " tentativas ");
        
        while (tentativas < tentativasmaximas && !acertou){
            
            System.out.println("\n Digite se palpite: ");
            int palpite = entrada.nextInt();
            
            tentativas++;
            
        if ( palpite == numerosecreto) {
            acertou = true;
            System.out.println(" Parabéns você acertou " + tentativas + "tentativas");
        } else if (palpite < numerosecreto ){
            System.out.println (" O numero é maior " + palpite + ".");
            
        } else {
            System.out.println("O número é menor que " + palpite + ".");
        }
        
        }
            if(!acertou) {
                
                System.out.println ("\n Suas tentativas acabaram ! o número era : " + numerosecreto);
            }
                entrada.close();

        
        
        
    }
}
