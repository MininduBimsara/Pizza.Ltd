package Pizza;

public class Pizza {
    private String name;
    private int price;
    private int pieces;


    public Pizza(String name, int price, int pieces) {
        this.name = name;
        this.price = price;
        this.pieces = pieces;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getPieces() {
        return pieces;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setPieces(int pieces) {
        this.pieces = pieces;
    }
}
