import java.util.*;
import java.io.*;

class program447
{
    public static void main(String A[])
    {
      try
      {
         Scanner sobj = new Scanner(System.in);
         
         System.out.println("Enter the name of Directory");
         String DirName = sobj.nextLine();

         File fobj = new File(DirName);

         if(fobj.exists())
         {
            System.out.println("Directory is Present");

            File Arr[] = fobj.listFiles();

            System.out.println("Number of file in the directory are :" + Arr.length);
         }
         else
         {
            System.out.println("There is no such Directory");
         }
      }
      catch(Exception eobj)
      {}
    }
}