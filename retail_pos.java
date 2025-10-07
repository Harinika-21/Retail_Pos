package assignment2;

public class retail_pos {
 {
	    private int id;
	    private String name;
	    private double unitPrice;
	    private int stock;
	    private TaxCategory taxCategory;

	    public Product(int id, String name, double unitPrice, int stock, TaxCategory taxCategory) {
	        this.id = id;
	        this.name = name;
	        this.unitPrice = unitPrice;
	        this.stock = stock;
	        this.taxCategory = taxCategory;
	    }

	    public int getId() { return id; }
	    public String getName() { return name; }
	    public double getUnitPrice() { return unitPrice; }
	    public int getStock() { return stock; }
	    public TaxCategory getTaxCategory() { return taxCategory; }

	    public void increaseStock(int quantity) { stock += quantity; }
	    public boolean decreaseStock(int quantity) {
	        if (quantity <= stock) {
	            stock -= quantity;
	            return true;
	        }
	        return false;
	    }

	    @Override
	    public String toString() {
	        return id + " - " + name + " | Price: " + unitPrice + " | Stock: " + stock + " | Tax: " + taxCategory;
	    }
	}

	// Supplier.java
	package assignment2;

	public class Supplier {
	    private int id;
	    private String name;
	    private String contact;

	    public Supplier(int id, String name, String contact) {
	        this.id = id;
	        this.name = name;
	        this.contact = contact;
	    }

	    public int getId() { return id; }
	    public String getName() { return name; }
	    public String getContact() { return contact; }

	    @Override
	    public String toString() {
	        return id + " - " + name + " (Contact: " + contact + ")";
	    }
	}

	// TaxCategory.java
	package assignment2;

	public enum TaxCategory {
	    ZERO(0.0),
	    REDUCED(0.05),
	    STANDARD(0.18);

	    private final double rate;

	    TaxCategory(double rate) {
	        this.rate = rate;
	    }

	    public double getRate() { return rate; }
	}

	// PurchaseOrderItem.java
	package assignment2;

	public class PurchaseOrderItem {
	    private Product product;
	    private int quantity;
	    private double unitCost;

	    public PurchaseOrderItem(Product product, int quantity, double unitCost) {
	        this.product = product;
	        this.quantity = quantity;
	        this.unitCost = unitCost;
	    }

	    public Product getProduct() { return product; }
	    public int getQuantity() { return quantity; }
	    public double getUnitCost() { return unitCost; }

	    public double getItemTotal() {
	        double tax = unitCost * quantity * product.getTaxCategory().getRate();
	        return (unitCost * quantity) + tax;
	    }

	    @Override
	    public String toString() {
	        return product.getName() + " | Qty: " + quantity + " | Unit Cost: " + unitCost + " | Total: " + getItemTotal();
	    }
	}

	// PurchaseOrder.java
	package assignment2;

	import java.util.*;

	public class PurchaseOrder {
	    private int id;
	    private Supplier supplier;
	    private List<PurchaseOrderItem> items = new ArrayList<>();
	    private boolean received = false;

	    public PurchaseOrder(int id, Supplier supplier) {
	        this.id = id;
	        this.supplier = supplier;
	    }

	    public void addItem(PurchaseOrderItem item) { items.add(item); }

	    public void receive() {
	        if (!received) {
	            for (PurchaseOrderItem item : items) {
	                item.getProduct().increaseStock(item.getQuantity());
	            }
	            received = true;
	        }
	    }

	    public double getTotalAmount() {
	        return items.stream().mapToDouble(PurchaseOrderItem::getItemTotal).sum();
	    }

	    @Override
	    public String toString() {
	        return "PurchaseOrder ID: " + id + " | Supplier: " + supplier.getName() + " | Total: " + getTotalAmount();
	    }
	}

	// SaleItem.java
	package assignment2;

	public class SaleItem {
	    private Product product;
	    private int quantity;

	    public SaleItem(Product product, int quantity) {
	        this.product = product;
	        this.quantity = quantity;
	    }

	    public Product getProduct() { return product; }
	    public int getQuantity() { return quantity; }

	    public double getItemTotal() {
	        double subtotal = product.getUnitPrice() * quantity;
	        double tax = subtotal * product.getTaxCategory().getRate();
	        return subtotal + tax;
	    }

	    @Override
	    public String toString() {
	        return product.getName() + " | Qty: " + quantity + " | Total: " + getItemTotal();
	    }
	}

	// Sale.java
	package assignment2;

	import java.util.*;

	public class Sale {
	    private int id;
	    private List<SaleItem> items = new ArrayList<>();

	    public Sale(int id) {
	        this.id = id;
	    }

	    public boolean addItem(SaleItem item) {
	        if (item.getProduct().getStock() < item.getQuantity()) {
	            System.out.println("Insufficient stock for product: " + item.getProduct().getName());
	            return false;
	        }
	        item.getProduct().decreaseStock(item.getQuantity());
	        items.add(item);
	        return true;
	    }

	    public double getTotalAmount() {
	        return items.stream().mapToDouble(SaleItem::getItemTotal).sum();
	    }

	    @Override
	    public String toString() {
	        return "Sale ID: " + id + " | Total: " + getTotalAmount();
	    }
	}

	