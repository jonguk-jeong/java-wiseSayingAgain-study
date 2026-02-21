package com.back;

public class WiseSaying {
    private int id = 0;
    private String content = "";
    private String author = "";

    public WiseSaying (int id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }

    // 게터 세터 단축키 : Alt + Insert
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
