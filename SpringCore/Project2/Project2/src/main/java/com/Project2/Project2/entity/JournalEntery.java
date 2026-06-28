package com.Project2.Project2.entity;

public class JournalEntery {
    private long id;
    private String title;
    private String content;

    public void setid(long id){
        this.id= id;
    }
    public void settitle(String title){
        this.title=title;
    }
    public void setid(String content){
        this.content=content;
    }
    public long getid( ){
        return id;
    }
    public String gettitle( ){
        return title;
    }
    public String getcontent( ){
        return content;
    }
}
