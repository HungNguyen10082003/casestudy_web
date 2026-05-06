package bt.casestudy.model.product_model;

public class Product {
    private int id;
    private String name;
    private String model;
    private int categoryId;
    private int brandId;
    private String description;
    private String status; // ACTIVE or INACTIVE

    // Constructors
    public Product() {}

    public Product(int id, String name, String model, int categoryId, int brandId, String description, String status) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.description = description;
        this.status = status;
    }

    public Product(String name, String model, int categoryId, int brandId, String description, String status) {
        this.name = name;
        this.model = model;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.description = description;
        this.status = status;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
