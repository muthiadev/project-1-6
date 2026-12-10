package com.kevin.gridviewcardviewx;

public class MenuItem {
    private final String judul;
    private final int icon;

    public MenuItem(String judul, int icon) {
        this.judul = judul;
        this.icon = icon;
    }

    public String getJudul() {
        return judul;
    }

    public int getIcon() {
        return icon;
    }
}
