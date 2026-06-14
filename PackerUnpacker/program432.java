import java.util.*;
import java.io.*;

class program432
{
    public static void main(String A[])   throws Exception
    {
        try
        {
             File fobj = new File("Marvellous.txt");
             fobj.createNewFile();
        }
        catch(IOException iobj)
        {}
        catch(Exception eobj)
        {}
    }
}