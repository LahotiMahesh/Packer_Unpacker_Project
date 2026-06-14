import java.util.*;
import java.io.*;

class program438
{
    public static void main(String A[])   throws Exception
    {
        try
        {
            Scanner sobj = new Scanner(System.in);
            System.out.println("Enter the name of file that you want to open :");

            String Fname = sobj.nextLine();

             File fobj = new File(Fname);

            if(fobj.exists())
             {
                FileInputStream fiobj = new FileInputStream(fobj);   //FileWriter // FileReader
                // String str = "Jay Ganesh ...";
                byte Arr[] = new byte[10];

                fiobj.read(Arr);

                String Str = new String(Arr);
                System.out.println("Data from file : " + Str);
             }
            else
             {                 
                System.out.println("File is not present in current directory..");
                return;
             }
        }
        catch(IOException iobj)
        {}
        catch(Exception eobj)
        {}
    }
}