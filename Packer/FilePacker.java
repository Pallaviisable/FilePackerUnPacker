///////////////////////////////////////////////////////////////
//
//  File Name   : FilePacker.java
//  Description : Packs multiple files from a directory into a 
//                single file with XOR-based encryption
//  Author      : Pallavi Sable
//
///////////////////////////////////////////////////////////////
package Packer;

import java.io.*;
import java.util.*;

public class FilePacker
{
    ///////////////////////////////////////////////////////////////
    // Constant Definitions
    ///////////////////////////////////////////////////////////////
    public static final int BUFFER_SIZE = 1024;
    public static final int HEADER_SIZE = 100;
    public static final byte ENCRYPTION_KEY = 0x11;

    ///////////////////////////////////////////////////////////////
    // Function Name : CreateHeader
    // Description   : Creates fixed-size header (100 bytes)
    // Input         : File object
    // Output        : Byte array (header)
    ///////////////////////////////////////////////////////////////
    public static byte[] CreateHeader(File file)
    {
        String Header = file.getName() + " " + file.length();

        StringBuilder sb = new StringBuilder(Header);

        while(sb.length() < HEADER_SIZE)
        {
            sb.append(" ");
        }

        return sb.toString().getBytes();
    }

    ///////////////////////////////////////////////////////////////
    // Function Name : EncryptBuffer
    // Description   : Applies XOR encryption on buffer data
    // Input         : Buffer array, valid data length
    // Output        : None (modifies buffer directly)
    ///////////////////////////////////////////////////////////////
    public static void EncryptBuffer(byte Buffer[], int size)
    {
        for(int i = 0; i < size; i++)
        {
            Buffer[i] = (byte)(Buffer[i] ^ ENCRYPTION_KEY);
        }
    }

    ///////////////////////////////////////////////////////////////
    // Function Name : PackFolder
    // Description   : Packs all files from folder into single file
    // Input         : Folder name, Packed file name
    // Output        : None
    ///////////////////////////////////////////////////////////////
    public static void PackFolder(String FolderName, String PackName) throws Exception
    {
        File fobj = new File(FolderName);

        if((fobj.exists()) && (fobj.isDirectory()))
        {
            System.out.println("Folder is present");

            File PackObj = new File(PackName);
            PackObj.createNewFile();

            FileOutputStream foobj = new FileOutputStream(PackObj);

            File fArr[] = fobj.listFiles();

            System.out.println("Number of files in the folder are : " + fArr.length);

            for(File file : fArr)
            {
                if(file.isFile())
                {
                    FileInputStream fiobj = new FileInputStream(file);

                    ///////////////////////////////////////////////////////////////
                    // Write Header
                    ///////////////////////////////////////////////////////////////
                    byte bHeader[] = CreateHeader(file);
                    foobj.write(bHeader, 0, HEADER_SIZE);

                    ///////////////////////////////////////////////////////////////
                    // Read + Encrypt + Write Data
                    ///////////////////////////////////////////////////////////////
                    byte Buffer[] = new byte[BUFFER_SIZE];
                    int iRet = 0;

                    while((iRet = fiobj.read(Buffer)) != -1)
                    {
                        EncryptBuffer(Buffer, iRet);
                        foobj.write(Buffer, 0, iRet);
                    }

                    fiobj.close();
                }
            }

            foobj.close();
            System.out.println("Packing completed successfully...");
        }
        else
        {
            System.out.println("There is no such folder");
        }
    }

}