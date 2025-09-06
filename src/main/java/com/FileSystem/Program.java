package com.FileSystem;
import java.io.*;
public class Program {

    public static void main(String args[]){

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean flag=true;
        FileSystemManager fileSystemManager=FileSystemManager.getInstance();
        while(flag){
            try{
                System.out.println("Enter command");
                String input = br.readLine();
                String[] inputArr=input.split(" ");
                String command=inputArr[0];
                switch(command){
                    case "mkdir":
                        if(inputArr.length<2) {
                            System.out.println("Invalid input");
                            break;
                        }
                        String path=inputArr[1];
                        fileSystemManager.createDirectiory(path);
                        break;
                    case "cd":
                        if(inputArr.length<2) {
                            System.out.println("Invalid input");
                            break;
                        }
                        path=inputArr[1];
                        fileSystemManager.changeDirectory(path);
                        break;
                    case "ls":
                        fileSystemManager.list();
                        break;
                    case "touch":
                        if(inputArr.length < 3){
                            System.out.println("Invalid Input");
                            break;
                        }
                        fileSystemManager.touch(inputArr[1],inputArr[2]);
                        break;
                    case "cat":
                        String fileName=inputArr[1];
                        fileSystemManager.cat(fileName);
                    case "exit":
                        return;
                    default:
                        System.out.println("Please enter valid input");


                }

            } catch(IOException e){
                System.out.println("Please retry");
            }

        }
    }
}
