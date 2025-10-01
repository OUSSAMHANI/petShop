package beans;

public class Orders {
	 private int id;
	    private int userId;
	    private int petId;
	    private int quantity;

	    public Orders() {
	    	super();
	    }

	    public Orders(int id, int userId, int petId, int quantity) {
	        this.id = id;
	        this.userId = userId;
	        this.petId = petId;
	        this.quantity = quantity;
	    }

	    // Getters and setters
	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public int getUserId() {
	        return userId;
	    }

	    public void setUserId(int userId) {
	        this.userId = userId;
	    }

	    public int getPetId() {
	        return petId;
	    }

	    public void setPetId(int petId) {
	        this.petId = petId;
	    }
	    public int getQuantity() {
	        return quantity;
	    }

	    public void setQuantity(int quantity) {
	        this.quantity = quantity;
	    }

	    @Override
	    public String toString() {
	        return "Order{" +
	                "id=" + id +
	                ", userId=" + userId +
	                ", petId=" + petId +
	                 ", quantity=" + quantity +
	                '}';
	    }
}
