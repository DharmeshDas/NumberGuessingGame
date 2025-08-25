import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int guessNumber = 0;
        int attempt = 0;
        int secretNumber = rand.nextInt(1000)+1;
        while(guessNumber != secretNumber ){
            System.out.println("Guess a number from 1 to 1000 :");
            while(attempt<10){
                guessNumber = sc.nextInt();//Take input from user
                attempt++;//Increases the attempt no. by 1.
                if(guessNumber==secretNumber){
                    System.out.println("Congretulation! You won the game.");
                    System.out.println("You guessNumber correct number"+" "+ guessNumber +" "+ "in" +" "+ attempt +" "+ "attempt.");
                    attempt=10;
                }else if(guessNumber > secretNumber){
                    System.out.println("Your guessed number is greater than the actual one. Guess again:");
                }else{
                    if(attempt==10){
                        System.out.println("Sorry! You lose the game. Play again!");
                        System.out.println("The Secret number is "+" "+ secretNumber +"  "+ "!!");
                        guessNumber=secretNumber;
                    }else{
                        System.out.println("Your guessed number is lower than the actual one. Guess again:");
                    }            
                }
            }
        }
        sc.close();
    }
}