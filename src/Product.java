public class Product {
    String SKU , Name , Price ,Commodities;

    public Product(String SKU, String name, String price, String commodities) {
        this.SKU = SKU;
        Name = name;
        Price = price;
        Commodities = commodities;
    }

    public String getCommodities() {
        return Commodities;
    }

    public void setCommodities(String commodities) {
        Commodities = commodities;
    }

    public String getSKU() {
        return SKU;
    }

    public void setSKU(String SKU) {
        this.SKU = SKU;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getPrice() {
        return Price;
    }

    public void setPrice(String price) {
        Price = price;
    }
}
