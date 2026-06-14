import java.util.*;
import java.io.*;

class program457
{
    public static void main(String A[])
    {
      try
      {
         String str = "     Marvellous Infosystems Pune by Piyush Manohar Khairnar    ";

         System.out.println("Original Length :" + str.length());

         str = str.trim();

         System.out.println("Updated Length :" + str.length());

         String Arr[] = str.split(" ");

         System.out.println("Number of token is :" + Arr.length);

         int i = 0;

         for(i = 0;i < Arr.length;i++)
         {
             System.out.println(Arr[i]);
         }

      }
      catch(Exception eobj)
      {}
    }
}