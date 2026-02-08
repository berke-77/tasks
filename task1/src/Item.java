public class Item {
    private String name;
    private String supplierName;
    private double salePrice;
    private double costPrice;

    public Item(String name, String supplierName, double salePrice, double costPrice) {
        this.name = name;
        this.supplierName = supplierName;
        this.salePrice = salePrice;
        this.costPrice = costPrice;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public String getSupplierName() {
        return supplierName;
    }
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }


    public double getSalePrice() {
        return salePrice;
    }
    public void setSalePrice(double salePrice) {
        this.salePrice = salePrice;
    }


    public double getCostPrice() {
        return costPrice;
    }
    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
    }


    public void increasePrice() {
        this.salePrice = this.salePrice * 1.20;
    }


    public double calculateProfit() {
        return this.salePrice - this.costPrice;
    }
}