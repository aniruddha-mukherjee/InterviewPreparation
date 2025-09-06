package com.FileSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Folder extends DataHolder {

    HashMap<String,File> files = new HashMap<>();
    //private final ArrayList<Folder> folders = new ArrayList<>();//
    private final HashMap<String,Folder> folders = new HashMap<>();

    public Folder getParent() {
        return parent;
    }

    private Folder parent;
    Folder(String name,Folder parent){
        super(name);
        this.parent=parent;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public HashMap<String, Folder> getFolders() {
        return folders;
    }

//    public  void addFolder(String folderName){
//        Folder newFolder = new Folder(folderName);
//        folders.put(folderName,newFolder);
//   }

   public void ls(){
        for(String key : folders.keySet()){
            System.out.println(key);
        }
       System.out.println();
   }

    public void touch(String fileName, String fileContent) {
        if(files.containsKey(fileName)){
            System.out.println("Such file already exists");
        }
        else{
            files.put(fileName,new File(fileName,fileContent));
        }
    }

    public void cat(String fileName) {
        if(!files.containsKey(fileName)){
            System.out.println("Such file does not exists please enter a valid file");
        }
        System.out.println("Content: "+files.get(fileName).getContent());
    }
}
