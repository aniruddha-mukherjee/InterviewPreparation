package com.FileSystem;

public class File extends DataHolder {
    private String content;
    File(String name,String content){
        super(name);
        this.content=content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
