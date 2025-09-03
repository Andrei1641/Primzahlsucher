import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner scaner = new Scanner(System.in);
        int maxZahl = scaner.nextInt();
        for(int i = 3; i < maxZahl; i++)
        {
            for(int j = 2; j < 10; j++)
            {
                if(i == j)
                {
                    continue;
                }
                if(i%j == 0)
                {
                    break;
                }
                if(j == 9)
                {
                    System.out.println(i);
                }
            }
        }
    }
}