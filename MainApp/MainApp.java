///////////////////////////////////////////////////////////////
//
//  File Name   : Main.java
//  Description : Entry point for File Packer & Unpacker
//  Author      : Pallavi Sable
//
///////////////////////////////////////////////////////////////

package MainApp;

import Packer.FilePacker;
import Unpacker.FileUnpacker;

import java.util.*;

class Main
{
    public static void main(String args[]) throws Exception
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     File Packer & Unpacker      ");
        System.out.println("=================================");

        System.out.println("1. Pack Files");
        System.out.println("2. Unpack Files");

        System.out.print("Enter your choice: ");
        int choice = sobj.nextInt();
        sobj.nextLine();

        if(choice == 1)
        {
            System.out.print("Enter folder name: ");
            String folder = sobj.nextLine();

            System.out.print("Enter packed file name: ");
            String pack = sobj.nextLine();

            FilePacker.PackFolder(folder, pack);
        }
        else if(choice == 2)
        {
            System.out.print("Enter packed file name: ");
            String file = sobj.nextLine();

            FileUnpacker.UnpackFile(file);
        }
        else
        {
            System.out.println("Invalid choice...");
        }
    }
}