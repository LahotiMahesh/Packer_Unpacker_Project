import java.util.*;
import java.io.*;

class MarvellousPacker
{
   private String PackName;
   private String DirName;

   public MarvellousPacker(String A,String B)
   {
      this.PackName = A;
      this.DirName = B;
   }

   public void PackingActivity()
   {
       try
      {
         System.out.println("--------------------------------------------------");
         System.out.println("------------- Marvellous Packer Unpacker ---------");
         System.out.println("--------------------------------------------------");
         System.out.println("----------------- Packing Activity ---------------");
         System.out.println("--------------------------------------------------");

         int i = 0, j = 0, iRet = 0, iCountFile = 0;

         File fobj = new File(DirName);
         
         //Check the existance of directory
         if((fobj.exists()) && (fobj.isDirectory()))
         {
            System.out.println(DirName + " is sucessfully opened");

            File Packobj = new File(PackName);

         //create a packed file
         boolean bRet = Packobj.createNewFile();

         if(bRet == false)
         {
            System.out.println("Unable to create Pack File");
            return;
         }

         System.out.println("Packed file gets successfully craeted with name :" + PackName);
      
         //Retrive all files from directory
            File Arr[] = fobj.listFiles();

          
           
            //Packed file object
            FileOutputStream foobj = new FileOutputStream(Packobj);
           
            //Buffer for read and write activity
            byte Buffer[] = new byte[1024];

            String Header = null;

            //Directory traversal
            for(i = 0;i < Arr.length;i++)
            {
                Header = Arr[i].getName() + " " + Arr[i].length();
                     
                //loop to form 100 byte header
                for(j = Header.length(); j < 100 ;j++)
               {
                       Header = Header + " ";
                       
               }

               //write header into packed file
               foobj.write(Header.getBytes());

               //Open file from directory for reading
               FileInputStream fiobj = new FileInputStream(Arr[i]);

               //Write contents of file into packed file
               while((iRet = fiobj.read(Buffer)) != -1)
               {
                    foobj.write(Buffer,0,iRet);
                    System.out.println("File name Scanned is :" + Arr[i].getName());   
                    System.out.println("File size read is :" + iRet);
               }

               fiobj.close();
               iCountFile++;
            }
            System.out.println("Packing activity done");
         
            System.out.println("--------------------------------------------------");
            System.out.println("------------ Statistical Report ------------------");
            System.out.println("--------------------------------------------------");

            //to be add
            System.out.println("Total files Packed : " + iCountFile);

            System.out.println("--------------------------------------------------");
            System.out.println("------   Thankyou for using our application ------");
            System.out.println("--------------------------------------------------");

         }
         else
         {
            System.out.println("There is no such Directory");
         }
      }  //End of try
      catch(Exception eobj)
      {}  
   } //End of Packing Activity Function
} //End of MarvellousPacker class

class program476
{
    public static void main(String A[])
    {
      try
      {
       
         Scanner sobj = new Scanner(System.in);
         
         System.out.println("Enter the name of Directory that you want to pack : ");
         String DirName = sobj.nextLine();

         System.out.println("Enter the name of file that you want to create for packing : ");
         String PackName = sobj.nextLine();

         MarvellousPacker mobj = new MarvellousPacker(PackName, DirName);

         mobj.PackingActivity();
      }
      catch(Exception eobj)
      {}
    }  //End of main
} // End of program467 class