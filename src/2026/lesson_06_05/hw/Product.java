
public class Product {

    private String prodCode; // eg X123
    private String prodType; // eg Sunscreen
    private String prodDescription; // about the product
    private Brand prodBrand; // an object of type Brand
    private int prodSale; // number of units sold

    // Constructor

    public Product(String prodCode, String prodType, String prodDescription, String prodBand, int prodSale){
        setProdCode(prodCode);
        setProdType(prodType);
        setProdDescription(prodDescription);
        setProdBrand(prodBrand);
        setProdSale(prodSale);
    }
    
    public String getProdCode() { return prodCode; }
    public String getProdType() { return prodType; }
    public String getProdDescription() { return prodDescription; }
    public Brand getProdBrand() { return prodBrand; }
    public int getProdSale() { return prodSale; }

    public void setProdCode(String prodCode) { this.prodCode = prodCode; }
    public void setProdType(String prodType) { this.prodType = prodType; }
    public void setProdDescription(String prodDescription) { this.prodDescription = prodDescription; }
    public void setProdBrand(Brand prodBrand) { this.prodBrand = prodBrand; }
    public void setProdSale(int prodSale) { this.prodSale = prodSale; }



} // end of Product class
