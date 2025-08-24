
// Source code is decompiled from a .class file using FernFlower decompiler.
import java.util.Random;
import java.util.Scanner;

class game {
   public int number;
   public int noofguess;
   public int inputnumber;

   public int getnoofguess() {
      return this.noofguess;
   }

   public void setnoofguess(int var1) {
      this.noofguess = var1;
   }

   game() {
      Random var1 = new Random();
      this.number = var1.nextInt(10);
   }

   void userinput() {
      System.out.println("Guess the number:");
      Scanner var1 = new Scanner(System.in);
      this.inputnumber = var1.nextInt();
   }

   boolean iscorrectno() {
      if (this.inputnumber == this.number) {
         System.out.println("correct answer ");
         return true;
      } else {
         if (this.inputnumber < this.number) {
            System.out.println("too low..");
         } else if (this.inputnumber > this.number) {
            System.out.println("too high..");
         }

         return false;
      }
   }

   public static void main(String[] args) {
     // ...existing code...
  
      game g = new game();
      while (true) {
         g.userinput();
         g.setnoofguess(g.getnoofguess() + 1);
         if (g.iscorrectno()) {
            System.out.println("You guessed in " + g.getnoofguess() + " attempts.");
            break;
         }
      }
   }
// ...existing code...
        }

