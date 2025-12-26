import java.util.Random;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {

Scanner input = new Scanner(System.in);
Random rand = new Random();
int number = rand.nextInt(101);
int guess = -1;

System.out.print("Welcome to a basic number guessing game!\n");
System.out.print("You have infinite tries!\n");

while (guess != number) {
    System.out.print("Pick a number from 0 to 100!\n");

    guess = input.nextInt();
    if (guess > number) {
        System.out.print("Lower!\n");
    }
    else if (guess < number) {
        System.out.print("Higher!\n");
    }
    else {
        System.out.print(guess + " Is Corrrect!!!!\n");
    }
    
}
input.close();
}
}

