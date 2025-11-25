public class DigitalProduct extends Product { //5
    //TODO: Complete this class
    public DigitalProduct(String cid, String cname, double cprice, double cprofit) {
        super(cid, cname, cprice, cprofit);
    }

    @Override
    public double calculatePrice() {
        double finalPrice = super.calculatePrice();
        double originalPrice = getPrice();
        return finalPrice - originalPrice*0.1;
    }
}
