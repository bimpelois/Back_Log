//Psuedo code
//
//A program that give ten question to user on simple artimetics.
//Initialise scores.
//Use loop statement to count questions.
//Use break to control attempt on each questionh question
//count correct attempt to sum total over ten.
//Time spent on each question recorded
//Measure total time spent in all

import java.util.Random;
import java.util.Scanner;
public class SimpleOperator{
public static void main(String[] args){
Scanner input= new Scanner(System.in);

Random random = new Random();
int scores = 0;

int totalQuestions = 10;

for(int count=1; count<=totalQuestions; count++){

System.out.println("questions from 1 to 10 : ");
int firstNumber = random.nextInt(50,100);
int secondNumber = random.nextInt(1,50);
System.out.println(firstNumber + "-" + secondNumber);

int correctAnswer = input.nextInt();

int answer= firstNumber - secondNumber;
if(correctAnswer!=answer){

System.out.println(firstNumber + "-" + secondNumber);

correctAnswer = input.nextInt();
}
if (correctAnswer == answer) {
 scores++; 
System.out.println("Correct 💯️💫️.You are a champion");
}


else {
System.out.println("Wrong ❌️. The correct answer is: " + answer);
}
}

System.out.println("\nYou scored: " + scores + " / " + totalQuestions);
}
}   

