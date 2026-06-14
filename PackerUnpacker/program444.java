import java.util.*;
import java.io.*;

class program443   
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
                FileInputStream fiobj = new FileInputStream(fobj);                 
                byte Arr[] = new byte[1024];             
                int iRet = 0;
                 
                System.out.println("Data from file is :");
                while((iRet = fiobj.read(Arr)) != -1)
                {
                    String str = new String(Arr,0,iRet);
                    System.out.print(str);
                }        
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