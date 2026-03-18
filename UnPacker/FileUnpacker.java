///////////////////////////////////////////////////////////////
//
//  File Name   : FileUnpacker.java
//  Description : Unpacks files from packed file and decrypts 
//                them using XOR technique
//  Author      : Pallavi Sable
//
///////////////////////////////////////////////////////////////
package Unpacker;

import java.io.*;
import java.util.*;

public class FileUnpacker
{
    ///////////////////////////////////////////////////////////////
    // Constant Definitions
    ///////////////////////////////////////////////////////////////
    public static final int HEADER_SIZE = 100;
    public static final byte DECRYPTION_KEY = 0x11;

    ///////////////////////////////////////////////////////////////
    // Function Name : ExtractHeader
    // Description   : Extracts filename and size from header
    // Input         : Header byte array
    // Output        : String array (filename, filesize)
    ///////////////////////////////////////////////////////////////
    public static String[] ExtractHeader(byte bHeader[])
    {
        String Header = new String(bHeader);
        Header = Header.trim();

        return Header.split(" ");
    }

    ///////////////////////////////////////////////////////////////
    // Function Name : DecryptBuffer
    // Description   : Applies XOR decryption
    // Input         : Buffer, size
    // Output        : None (modifies buffer)
    ///////////////////////////////////////////////////////////////
    public static void DecryptBuffer(byte Buffer[], int size)
    {
        for(int i = 0; i < size; i++)
        {
            Buffer[i] = (byte)(Buffer[i] ^ DECRYPTION_KEY);
        }
    }

    ///////////////////////////////////////////////////////////////
    // Function Name : UnpackFile
    // Description   : Reads packed file and extracts all files
    // Input         : Packed file name
    // Output        : None
    ///////////////////////////////////////////////////////////////
    public static void UnpackFile(String FileName) throws Exception
    {
        File fpackobj = new File(FileName);

        if(!fpackobj.exists())
        {
            System.out.println("Error : There is no such packed file");
            return;
        }

        FileInputStream fiobj = new FileInputStream(fpackobj);

        byte bHeader[] = new byte[HEADER_SIZE];

        ///////////////////////////////////////////////////////////////
        // Process packed file
        ///////////////////////////////////////////////////////////////
        while(fiobj.read(bHeader, 0, HEADER_SIZE) == HEADER_SIZE)
        {
            ///////////////////////////////////////////////////////////////
            // Extract Header Info
            ///////////////////////////////////////////////////////////////
            String Tokens[] = ExtractHeader(bHeader);

            String FileNameExtract = Tokens[0];
            int FileSize = Integer.parseInt(Tokens[1]);

            System.out.println("File name : " + FileNameExtract);
            System.out.println("File size : " + FileSize);

            ///////////////////////////////////////////////////////////////
            // Create Output File
            ///////////////////////////////////////////////////////////////
            File fobj = new File(FileNameExtract);
            fobj.createNewFile();

            FileOutputStream foobj = new FileOutputStream(fobj);

            ///////////////////////////////////////////////////////////////
            // Read Data
            ///////////////////////////////////////////////////////////////
            byte Buffer[] = new byte[FileSize];
            fiobj.read(Buffer, 0, FileSize);

            ///////////////////////////////////////////////////////////////
            // Decrypt Data
            ///////////////////////////////////////////////////////////////
            DecryptBuffer(Buffer, FileSize);

            ///////////////////////////////////////////////////////////////
            // Write Data
            ///////////////////////////////////////////////////////////////
            foobj.write(Buffer, 0, FileSize);

            foobj.close();
        }

        fiobj.close();
        System.out.println("Unpacking completed successfully...");
    }

}