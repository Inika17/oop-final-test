public class Product { //10 marks
    //TODO: Complete this class
    private String id;
    private String name;
    private double price;
    private double profit;
    public Product(String cid, String cname, double cprice, double cprofit){
        id = cid;
        name = cname;
        price = cprice;
        profit = cprofit;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }

    public double calculatePrice(){
        return price + (price * profit/100);
    }
}
