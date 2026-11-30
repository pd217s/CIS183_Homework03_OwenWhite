package com.example.cis183_homework03_program1;

public class Major {
    private int id;
    private String name;
    private String prefix;

    public Major(String name, String prefix, int id) {
        this.name = name;
        this.prefix = prefix;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return  "id=" + id +
                ", name='" + name + '\'' +
                ", prefix='" + prefix + '\'';
    }
}
