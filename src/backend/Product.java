package backend;

public class Product {
    private String id;
    private String productType;
    private String name;
    private double price;
    private String imagePath;

    public Product(String id, String productType,String name, double price, String imagePath) {
        this.id = id;
        this.productType = productType;
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
    }

    public String getId() {return id;}
    public String getProductType() {return productType;}
    public String getName() {return name;}
    public double getPrice() {return price;}
    public String getImagePath() {return imagePath;}
}
