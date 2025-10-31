package models;

public class Setlist {
    private int concertId;
    private String concertName;
    private int trackId;
    private String trackName;
    private int orderNumber;

    public Setlist(int concertId, String concertName, int trackId, String trackName, int orderNumber) {
        this.concertId = concertId;
        this.concertName = concertName;
        this.trackId = trackId;
        this.trackName = trackName;
        this.orderNumber = orderNumber;
    }

    public int getConcertId() { return concertId; }
    public String getConcertName() { return concertName; }
    public int getTrackId() { return trackId; }
    public String getTrackName() { return trackName; }
    public int getOrderNumber() { return orderNumber; }

    public void setOrderNumber(int orderNumber) { this.orderNumber = orderNumber; }
}
