public class Product implements BillCalculator {

    int productId;
    String name;
    int quantity;
    double unitPrice;
    double total;

    public Product(int productId, String name, int quantity, double unitPrice) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = calculate(quantity, unitPrice);
    }

    
    public double calculate(int quantity, double unitPrice) {
        return quantity * unitPrice;
    }
}

