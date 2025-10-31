package models;

public class MerchSale {
    private int concertId;
    private int merchandiseId;
    private int quantity;
    private String date;
    private String concertName;
    private String merchandiseName;

    public MerchSale(int concertId, int merchandiseId, int quantity, String date,
                     String concertName, String merchandiseName) {
        this.concertId = concertId;
        this.merchandiseId = merchandiseId;
        this.quantity = quantity;
        this.date = date;
        this.concertName = concertName;
        this.merchandiseName = merchandiseName;
    }

    public MerchSale(int concertId, int merchandiseId, int quantity, String date) {
        this(concertId, merchandiseId, quantity, date, "", "");
    }

    public int getConcertId() { return concertId; }
    public void setConcertId(int concertId) { this.concertId = concertId; }

    public int getMerchandiseId() { return merchandiseId; }
    public void setMerchandiseId(int merchandiseId) { this.merchandiseId = merchandiseId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getConcertName() { return concertName; }
    public void setConcertName(String concertName) { this.concertName = concertName; }

    public String getMerchandiseName() { return merchandiseName; }
    public void setMerchandiseName(String merchandiseName) { this.merchandiseName = merchandiseName; }
}
