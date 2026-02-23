package tr.com.sisbank.model;

public class BaseModel {

	private int id = -1;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public boolean isNew() {
		if (id == -1)
			return true;
		return false;
	}
	
}
