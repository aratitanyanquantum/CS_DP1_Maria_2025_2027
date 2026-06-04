
public class Brand {

    private String brandName; // eg Safesun
    private double brandPrice; // price of the product of this brand
    public Brand(String brandName, double brandPrice) {
        this.brandName = brandName;
        this.brandPrice = brandPrice;
    }

    public String getBrandName() { return brandName; }
    public double getBrandPrice() { return brandPrice; }

    public void setBrandName(String brandName) { this.brandName = brandName; }
    public void setBrandPrice(float brandPrice) { this.brandPrice = brandPrice; }
        
    // all accessor and mutator methods are present but not shown

} // end of Brand class
