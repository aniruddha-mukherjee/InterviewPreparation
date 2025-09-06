package com.Inmemory.BST;
import java.io.*;

public class Program {

    public static void main(String args[])  {

        boolean flag = true;
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BSTManager bstManager = BSTManager.getInstance();
            while (flag == true) {
                System.out.println("Insert or Search or Print or exit");
                String input = br.readLine();
                switch (input) {
                    case "Insert":
                        System.out.println("Enter the no you want to insert");
                        int num = Integer.parseInt(br.readLine());
                        bstManager.insert(num);
                        break;
                    case "Search":
                        System.out.println("Enter the no you want to search");
                        int num1 = Integer.parseInt(br.readLine());
                        boolean result = bstManager.search(num1);
                        if (result) {
                            System.out.println("Found");
                        } else {
                            System.out.println(("Not found"));
                        }
                        break;
                    case "print":
                        bstManager.print();
                        break;
                    case "exit":
                        return;
                    default:
                        System.out.println("f");
                        break;

                }
            }
        } catch(IOException e){
            System.out.println("Please provide correct input");
        }

    }

}
