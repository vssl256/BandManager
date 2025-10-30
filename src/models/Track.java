package models;

public class Track {
    private int id;
    private String title;
    private String album;
    private String tabs;
    private String lyrics;

    public Track(int id, String title, String album, String tabs, String lyrics) {
        this.id = id;
        this.title = title;
        this.album = album;
        this.tabs = tabs;
        this.lyrics = lyrics;
    }

    public Track(int id, String title, String album) {
        this.id = id;
        this.title = title;
        this.album = album;
    }

    public Track(String title, String album, String tabs, String lyrics) {
        this(-1, title, album, tabs, lyrics);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAlbum() { return album; }
    public void setAlbum(String album) { this.album = album; }

    public String getTabs() { return tabs; }
    public void setTabs(String tabs) { this.tabs = tabs; }

    public String getLyrics() { return lyrics; }
    public void setLyrics(String lyrics) { this.lyrics = lyrics; }

}
