package models;

public class Concert {
    private int id;
    private String date;
    private String city;
    private String venue;
    private int royalty;
    private int expenses;

    public Concert(int id, String date, String city, String venue, int royalty, int expenses) {
        this.id = id;
        this.date = date;
        this.city = city;
        this.venue = venue;
        this.royalty = royalty;
        this.expenses = expenses;
    }

    public int getId() { return id; }
    public String getDate() { return date; }
    public String getCity() { return city; }
    public String getVenue() { return venue; }
    public int getRoyalty() { return royalty; }
    public int getExpenses() { return expenses; }

    public int getProfit() { return royalty - expenses; }
}
