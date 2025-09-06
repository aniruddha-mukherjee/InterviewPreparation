package com.FileSystem;

public class FileSystemManager {


    private static final FileSystemManager INSTANCE = new FileSystemManager();
    private Folder root= new Folder("/",null);
    private Folder currentFolder = root;
    private FileSystemManager(){}
    public static FileSystemManager getInstance(){
        return INSTANCE;
    }


    public void createDirectiory(String path){
        String[] paths=path.split("/");
        FolderUtil.createDirectory(root,paths,0);
    }

    public void changeDirectory(String path){
        String[] pathArr = path.split("/");
        currentFolder = FolderUtil.changeDirectory(currentFolder,pathArr,0);
    }
    public void list(){

        currentFolder.ls();
    }

    public void touch(String fileName, String fileContent) {

        currentFolder.touch(fileName,fileContent);
    }

    public void cat(String fileName) {

        currentFolder.cat(fileName);
    }
}
