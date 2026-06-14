import java.util.*;
import java.io.*;

class program433
{
    public static void main(String A[])   throws Exception
    {
        try
        {
            Scanner sobj = new Scanner(System.in);
            System.out.println("Enter the name of file that you want to create :");

            String Fname = sobj.nextLine();

             File fobj = new File(Fname);

            if(fobj.exists())
             {
                 System.out.println("File already exists...");
             }
            else
             {
                 fobj.createNewFile();
                 System.out.println("File is Successfully Created...");
             }
        }
        catch(IOException iobj)
        {}
        catch(Exception eobj)
        {}
    }
}