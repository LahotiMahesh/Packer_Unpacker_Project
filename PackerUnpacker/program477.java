import java.util.*;
import java.io.*;

class MarvellousUnpacker
{
   private String PackName;

   public MarvellousUnpacker(String A)
   {
        this.PackName = A;
   }

   public void UnpackingActivity()
   {
       try
      {
         System.out.println("--------------------------------------------------");
         System.out.println("------------- Marvellous Packer Unpacker ---------");
         System.out.println("--------------------------------------------------");
         System.out.println("----------------- UnPacking Activity ---------------");
         System.out.println("--------------------------------------------------");

         String Header = null;
         File fobjnew = null;
         int FileSize = 0,iRet = 0,iCountFile = 0;

         File fobj = new File(PackName);

         //if packed file is not present
         if(!fobj.exists())
         {
               System.out.println("Unable to access Packed File");
               return;
         }

         System.out.println("Packed file sucessfully opened");
         FileInputStream fiobj = new FileInputStream(fobj);

         //Buffer to read the header
         byte HeaderBuffer[] = new byte[100];

         //Scanned the packed file to extract the file from it
         while((iRet = fiobj.read(HeaderBuffer,0,100)) != -1)
         {
        //Convert Byte Array to String 
         Header = new String(HeaderBuffer);

         Header = Header.trim();

         //Tokenize the header into two parts
         String Tokens[] = Header.split(" ");

         fobjnew = new File(Tokens[0]);

         //Create New File to Extract
         fobjnew.createNewFile();  

         FileSize = Integer.parseInt(Tokens[1]);

         // create new Buffer to store the data
         byte Buffer[] = new byte[FileSize];

         FileOutputStream foobj = new FileOutputStream(fobjnew);   

         //Read the data from pakced file
         fiobj.read(Buffer,0,FileSize);

         //Write the data into extracted file
         foobj.write(Buffer,0,FileSize); 
         
         System.out.println("File Unpacked with name : " + Tokens[0] + "having size " + FileSize);

         iCountFile++;

         foobj.close();
        }//End of While
        
         System.out.println("--------------------------------------------------");
         System.out.println("------------ Statistical Report ------------------");
         System.out.println("--------------------------------------------------");

         System.out.println("Total number of File unpacked :" + iCountFile);

         System.out.println("Total files Packed : " + iCountFile);
         System.out.println("--------------------------------------------------");
         System.out.println("------   Thankyou for using our application ------");
         System.out.println("--------------------------------------------------");


         fiobj.close();
        }
      catch(Exception eobj)
      {}  
   }
}

class program477x
{
    public static void main(String A[])
    {
      try
      {
         Scanner sobj = new Scanner(System.in);
         
         System.out.println("Enter the name of file which contain packed data : ");
         String PackName = sobj.nextLine();

         MarvellousUnpacker mobj = new MarvellousUnpacker(PackName);
         mobj.UnpackingActivity();

        }
      catch(Exception eobj)
      {}
    }  //End of main
} // End of program475 class