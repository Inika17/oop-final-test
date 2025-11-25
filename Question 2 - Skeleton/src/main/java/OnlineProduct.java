public class OnlineProduct extends Product{ //10
    //TODO: Complete this class
    private int deliveryRegion;
    public OnlineProduct(String cid, String cname, double cprice, double cprofit, int cdeliveryRegion) {
        super(cid, cname, cprice, cprofit);
        deliveryRegion = cdeliveryRegion;
    }

    public int getDeliveryRegion() {
        return deliveryRegion;
    }

    public void setDeliveryRegion(int deliveryRegion) {
        this.deliveryRegion = deliveryRegion;
    }

    public double calculateDeliveryCost(){
        switch(getDeliveryRegion()){
            case 0 : return 1;
            case 1 : return 1.05;
            case 2 : return 1.08;
            case 3: return 50;
            default: return 50;
        }
    }
    @Override
    public double calculatePrice() {
        if (calculateDeliveryCost() != 50) {
            return super.calculatePrice() * calculateDeliveryCost();
        }
        else {
            return super.calculatePrice() + 50;
        }
    }
}
