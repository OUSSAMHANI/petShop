package beans;

public class PetCategory {
	  private int id;
	    private String nameCategory;

	    public PetCategory() {
	    	super();
	    }

	    public PetCategory(int id, String nameCategory) {
	        this.id = id;
	        this.nameCategory = nameCategory;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getNameCategory() {
	        return nameCategory;
	    }

	    public void setNameCategory(String nameCategory) {
	        this.nameCategory = nameCategory;
	    }

	    @Override
	    public String toString() {
	        return "PetCategory{" +
	                "id=" + id +
	                ", name='" + nameCategory + '\'' +
	                '}';
	    }
}
