import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Podaj wysokosc: ");
    int height = sc.nextInt();
    System.out.println("Podaj znak: ");
    char ch = sc.next().charAt(0);
    for (int i = 0; i < height; i++) {
      System.out.print(ch);
    }
    System.out.println();
    for (int j = 0; j < height - 2; j++) {
      System.out.print(ch);
      for (int k = 0; k < height - 2; k++) {
        System.out.print(" ");
      }
      System.out.print(ch);
      System.out.println();
    }

    if (height > 1) {
      for (int i = 0; i < height; i++)
        System.out.print(ch);
    }
    /// -----------------------------------------------------------------------------
    int n = height;
    for (int row = height+2; row <= n; row++)
      {
      for (int s = 0; s < n - row; s++)
      System.out.print("");
    
    if (row == height+2)
    {
      System.out.print(ch);}
       if (row == n){
        System.out.print(ch*2);}
      else if (row < n){    
        System.out.print(ch);}    
        for (int in = 0; s < n - row; in++){
          System.out.print(" ");}
    }
    else{
      for(int star=0; star<n; star++)
        System.out.print(ch);
        }
        System.out.println();
    }
}}
