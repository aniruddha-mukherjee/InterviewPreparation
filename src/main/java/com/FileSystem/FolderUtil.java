package com.FileSystem;

public class FolderUtil {
    public static void createDirectory(Folder currentRoot, String[] path,int i){
        if(i>=path.length){
            return;
        }
        String curr=path[i];
        if(!currentRoot.getFolders().containsKey(curr)){
            currentRoot.getFolders().put(curr,new Folder(curr,currentRoot));
        }
        createDirectory(currentRoot.getFolders().get(curr),path,i+1);
    }

    public static Folder changeDirectory(Folder currentFolder, String[] pathArr,int i) {
       if(i>=pathArr.length){
           return currentFolder;
       }
       if(pathArr[i].equals("..")){
           currentFolder=currentFolder.getParent();
       }
       else{
           if(!currentFolder.getFolders().containsKey(pathArr[i])){
               System.out.println("No such directory exists");
           }
           else{
               currentFolder=currentFolder.getFolders().get(pathArr[i]);
           }
       }


       return changeDirectory(currentFolder,pathArr,i+1);


    }
}
