import java.util.*;
public class random{
    public static void main(String[] args){
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        int num;
        int secretnumber = rand.nextInt(100)+1;
            do{
                System.out.println("Enter a Number to Between 1 to 100");
                num = sc.nextInt();
                if(num >= 1 && num <= 100){
                    if(num > secretnumber){
                        System.out.println("Too High");
                    }
                    else if(num < secretnumber){
                        System.out.println("Too Low");
                    }
                    else{
                        System.out.println("Congratulations! you Guessed the number: "+secretnumber);
                    }
                }
                else{
                    System.out.println("Out of Range");
                }
            }while(num != secretnumber);
        }    }
