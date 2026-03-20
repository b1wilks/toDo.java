import java.util.Scanner;
import java.util.ArrayList;
public class toDoList
{
   public static void main(String[]args)
   {
      ArrayList<String> toDo= new ArrayList<>();
      Scanner keyboard= new Scanner(System.in);
      System.out.println("Welcome to the toDo list!");
      //System.out.println("1)Add a task\n2)Remove a task\n3)View your tasks\n4)Exit");
      
      
      boolean use= true;
      while(use)
      {
         System.out.println("1)Add a task\n2)Remove a task\n3)View your tasks\n4)Exit");
         int choice= keyboard.nextInt();
         keyboard.nextLine();
         if(choice==1)
         {
            System.out.println("What is your chore: ");
            String chore=keyboard.nextLine();
            toDo.add(chore);
            System.out.println();
            System.out.println();
            
         }
         else if(choice==2)
         {
            System.out.println("What task do you want to remove?: ");
            int rem= keyboard.nextInt();
            if(rem>0 && rem<= toDo.size())
            {
               toDo.remove(rem-1);
            }
            else
               System.out.println("This task number is not in your list.");
            System.out.println();
            System.out.println();
         }
         else if(choice==3)
         {
            if(toDo.size()==0)
            {
               System.out.println("You have not added any tasks.");
            }
            else
            {
               System.out.println("Here is your list:\n");
               for(int i=0; i<toDo.size(); i++)
               {
                  System.out.println((i+1)+")"+toDo.get(i));
               }
            }
            System.out.println();
            System.out.println();
         }
         else if(choice==4)
         {
            System.out.println("Thank you!");
            use=false;
         }
         else
         {
            System.out.println("Invalid. Try again.");
            System.out.println();
            System.out.println();
            continue;
         }
      }
      
      
   }
}