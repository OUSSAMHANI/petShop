package beans;

public class Pet {
	private int id;
    private String description;
    private int categoryId;
    private String images;
    private String status;
    private double price;
    private String name;

   
    public Pet() {
    	super();
    }

    public Pet(int id, String description, int categoryId, String images, String status, double price, String name) {
        this.id = id;
        this.description = description;
        this.categoryId = categoryId;
        this.images = images;
        this.status = status;
        this.price = price;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Pet{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", categoryId=" + categoryId +
                ", images='" + images + '\'' +
                ", status='" + status + '\'' +
                ", price=" + price +
                ", name='" + name + '\'' +
                '}';
    }

}
