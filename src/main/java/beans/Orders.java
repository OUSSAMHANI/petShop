package beans;

public class Orders {
	 private int id;
	    private int userId;
	    private int petId;

	    public Orders() {
	    	super();
	    }

	    public Orders(int id, int userId, int petId) {
	        this.id = id;
	        this.userId = userId;
	        this.petId = petId;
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

	    @Override
	    public String toString() {
	        return "Order{" +
	                "id=" + id +
	                ", userId=" + userId +
	                ", petId=" + petId +
	                '}';
	    }
}
