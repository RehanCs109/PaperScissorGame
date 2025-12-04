import java.util.Random;
import java.util.Scanner;
     class Game{
     
          public static void main(String[] args) {
               System.out.println("HERE I AM GOING TO PLAY THE PAPER ROCK AND SCISSOR GAME");
               System.out.println("LET'S See who is going to win....");
              try (Scanner sc=new Scanner(System.in)){
               System.out.println("Enter a number between (0-2)");
               System.out.println("ROCK:0");
               System.out.println("PAPER:1");
               System.out.println("SCISSOR :2");
               int UserChoice=sc.nextInt();
               Random rand=new Random();
               int ComputerChoice=rand.nextInt(3);
               System.out.println(ComputerChoice);
               // if it comes 0 it means random number is Rock :a close hand.
               // if it comes 1 it means it is paper :a flat hand..
              // if it comes 2 it means it is :scissor....
             switch (UserChoice){
               case 0 :{
                     if(ComputerChoice==0){
                         System.out.println(" GAME TIED ");
                         System.out.println("TRY AGGAIN FOR MEETING THE WINNER");
                    }
                    else if(ComputerChoice>0 &&ComputerChoice <2){
                         System.out.println("GAME LOST");
                         System.out.println("PAPER WILL DAMAGE TO THE ROCK");
                    }
                    else if(ComputerChoice==2){
                         System.out.println("ASTONISHING! YOU HAD WON THE GAME");
                         System.out.println("ROCK WILL DAMAGE TO THE SCISSOR");
                    }
                    break;
               }
                    case 1:{
                          if(ComputerChoice>0&&ComputerChoice<2){
                         System.out.println(" GAME TIED ");
                         System.out.println("TRY AGGAIN FOR MEETING THE WINNER");
                    }
                    else if(ComputerChoice==0){
                         System.out.println("HUURAH ! WON THE GAME");
                         System.out.println("PAPER WILL DAMAGE TO THE ROCK");
                    }
                    else if(ComputerChoice==2){
                         System.out.println("OHHH NO!!! GAME LOST");
                         System.out.println("SCISSOR WILL CUT THE PAPER");
                    }
                    break;
               }
                    case  2:{
                           if(ComputerChoice>0&&ComputerChoice<2){
                         System.out.println(" CONGRATS ! YOU ARE THE WINNER OF GAME");
                         System.out.println("SCISSOR WILL BEATS THE PAPER");
                           }
                    else if(ComputerChoice==0){
                         System.out.println("OHHH NOOOO! GAME LOST");
                         System.out.println("ROCK WILL BEATS THE SCISSOR");;
                    }
                    else if(ComputerChoice==2){
                         System.out.println("GAME TIED");
                         System.out.println("TRY AGAIN :TO MEAT THE WINNER");
                    }
                    break;
               }
                    default :{
                    {
                    System.out.println("OHHH NO you are out of bounnds");
                    System.out.println("YOU SHOULD HAVE TO ENTER ( 0 ,1 or 2)");
                    }
               }
                          
              }
          }
        
     } 
}
